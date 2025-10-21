package org.example.compute;

import org.example.models.*;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Compute {

    public static List<CustomerTurnover> process(AllData data) throws ParseException {
        Map<Long, BigDecimal> customerTurnoverMap = calculateCustomerTurnover(data);

        Map<Long, String> customerEmailMap = data.getCustomers().stream()
                .collect(Collectors.toMap(Customer::getCustomerID, Customer::getEmail, (e1, e2) -> e1));

        List<CustomerTurnover> customerTurnovers = customerTurnoverMap.entrySet().stream()
                .map(entry -> new CustomerTurnover(
                        entry.getKey(),
                        customerEmailMap.get(entry.getKey()),
                        entry.getValue()
                ))
                .collect(Collectors.toList());


        customerTurnovers.sort((c1, c2) -> c2.getTurnover().compareTo(c1.getTurnover()));

        printRandomEntries(customerTurnovers);

        double quantile = 0.025;
        int totalCustomers = customerTurnovers.size();
        int topNCustomers = (int) Math.ceil(totalCustomers * quantile);
        List<CustomerTurnover> topCustomers = customerTurnovers.subList(0, topNCustomers);

        System.out.println("Number of top customers: " + topCustomers.size());
        analyzeQuantiles(customerTurnovers, quantile);

        return customerTurnovers;
    }

    private static void printRandomEntries(List<CustomerTurnover> customerTurnovers) {
        System.out.println("Random 10 entries from customer turnovers:");
        List<CustomerTurnover> shuffledList = new ArrayList<>(customerTurnovers);
        Collections.shuffle(shuffledList);
        int printCount = Math.min(10, shuffledList.size());
        for (int i = 0; i < printCount; i++) {
            CustomerTurnover ct = shuffledList.get(i);
            System.out.printf("CustomerID: %d, Email: %s, Turnover: %.2f%n",
                    ct.getCustomerID(), ct.getEmail(), ct.getTurnover());
        }
    }

    private static Map<Long, BigDecimal> calculateCustomerTurnover(AllData data) throws ParseException {
        Map<Long, BigDecimal> customerTurnover = new HashMap<>();
        Map<Integer, BigDecimal> contentPrices = data.getContentPrices().stream()
                .collect(Collectors.toMap(ContentPrice::getContentID, ContentPrice::getPrice, (p1, p2) -> p1));

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date filterDate = sdf.parse("2020-04-01");
        Timestamp filterTimestamp = new Timestamp(filterDate.getTime());

        for (CustomerEventData eventData : data.getCustomerEventData()) {
            if (eventData.getEventTypeID() == 6 && eventData.getEventDate().after(filterTimestamp)) {
                BigDecimal price = contentPrices.getOrDefault(eventData.getContentID(), BigDecimal.ZERO);
                BigDecimal turnover = price.multiply(new BigDecimal(eventData.getQuantity()));
                customerTurnover.merge(eventData.getCustomerID(), turnover, BigDecimal::add);
            }
        }
        return customerTurnover;
    }

    private static void analyzeQuantiles(List<CustomerTurnover> sortedCustomers, double quantile) {
        int totalCustomers = sortedCustomers.size();
        int quantileSize = (int) Math.ceil(totalCustomers * quantile);
        int numQuantiles = (int) Math.ceil(1.0 / quantile);

        System.out.println("Quantile Analysis:");
        for (int i = 0; i < numQuantiles; i++) {
            int startIndex = i * quantileSize;
            int endIndex = Math.min(startIndex + quantileSize, totalCustomers);
            if (startIndex >= endIndex) break;

            List<CustomerTurnover> quantileGroup = sortedCustomers.subList(startIndex, endIndex);
            BigDecimal maxCA = quantileGroup.get(0).getTurnover();
            BigDecimal minCA = quantileGroup.get(quantileGroup.size() - 1).getTurnover();
            int numClients = quantileGroup.size();

            System.out.printf("Quantile %d (%.1f%%-%.1f%%): Clients=%d, Max CA=%.2f, Min CA=%.2f%n",
                    i + 1, i * quantile * 100, (i + 1) * quantile * 100, numClients, maxCA, minCA);
        }
    }
}

