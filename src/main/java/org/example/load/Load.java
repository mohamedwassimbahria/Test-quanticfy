package org.example.load;
import org.example.database.Database;
import org.example.models.*;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import java.util.List;
public class Load {
    public static AllData loadAllData() throws SQLException {
        AllData allData = new AllData();
        allData.setCustomers(loadCustomers());
        allData.setCustomerData(loadCustomerData());
        allData.setCustomerEvents(loadCustomerEvents());
        allData.setCustomerEventData(loadCustomerEventData());
        allData.setContents(loadContents());
        allData.setContentPrices(loadContentPrices());
        allData.setChannelTypes(loadChannelTypes());
        allData.setEventTypes(loadEventTypes());
        return allData;
    }

    private static List<Customer> loadCustomers() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        Connection conn = Database.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Customer")) {
            while (rs.next()) {
                Customer customer = new Customer();
                customer.setCustomerID(rs.getLong("CustomerID"));
                customer.setClientCustomerID(rs.getString("ClientCustomerID"));
                customer.setInsertDate(rs.getTimestamp("InsertDate"));
                customers.add(customer);
            }
        }
        return customers;
    }

    private static List<CustomerData> loadCustomerData() throws SQLException {
        List<CustomerData> customerData = new ArrayList<>();
        Connection conn = Database.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM CustomerData")) {
            while (rs.next()) {
                CustomerData data = new CustomerData();
                data.setCustomerDataID(rs.getLong("CustomerDataID"));
                data.setCustomerID(rs.getLong("CustomerID"));
                data.setChannelTypeID(rs.getInt("ChannelTypeID"));
                data.setInsertDate(rs.getTimestamp("InsertDate"));
                customerData.add(data);
            }
        }
        return customerData;
    }

    private static List<CustomerEvent> loadCustomerEvents() throws SQLException {
        List<CustomerEvent> customerEvents = new ArrayList<>();
        Connection conn = Database.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM CustomerEvent")) {
            while (rs.next()) {
                CustomerEvent event = new CustomerEvent();
                event.setEventID(rs.getLong("EventID"));
                event.setClientEventID(rs.getLong("ClientEventID"));
                event.setInsertDate(rs.getTimestamp("InsertDate"));
                customerEvents.add(event);
            }
        }
        return customerEvents;
    }

    private static List<CustomerEventData> loadCustomerEventData() throws SQLException {
        List<CustomerEventData> customerEventData = new ArrayList<>();
        Connection conn = Database.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM CustomerEventData")) {
            while (rs.next()) {
                CustomerEventData data = new CustomerEventData();
                data.setEventDataID(rs.getLong("EventDataID"));
                data.setEventID(rs.getLong("EventID"));
                data.setContentID(rs.getInt("ContentID"));
                data.setCustomerID(rs.getLong("CustomerID"));
                data.setEventTypeID(rs.getInt("EventTypeID"));
                data.setEventDate(rs.getTimestamp("EventDate"));
                data.setQuantity(rs.getInt("Quantity"));
                data.setInsertDate(rs.getTimestamp("InsertDate"));
                customerEventData.add(data);
            }
        }
        return customerEventData;
    }

    private static List<Content> loadContents() throws SQLException {
        List<Content> contents = new ArrayList<>();
        Connection conn = Database.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Content")) {
            while (rs.next()) {
                Content content = new Content();
                content.setContentID(rs.getInt("ContentID"));
                content.setClientContentID(rs.getLong("ClientContentID"));
                content.setInsertDate(rs.getTimestamp("InsertDate"));
                contents.add(content);
            }
        }
        return contents;
    }

    private static List<ContentPrice> loadContentPrices() throws SQLException {
        List<ContentPrice> contentPrices = new ArrayList<>();
        Connection conn = Database.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM ContentPrice")) {
            while (rs.next()) {
                ContentPrice price = new ContentPrice();
                price.setContentPriceID(rs.getInt("ContentPriceID"));
                price.setContentID(rs.getInt("ContentID"));
                price.setPrice(rs.getBigDecimal("Price"));
                price.setCurrency(rs.getString("Currency"));
                price.setInsertDate(rs.getTimestamp("InsertDate"));
                contentPrices.add(price);
            }
        }
        return contentPrices;
    }

    private static List<ChannelType> loadChannelTypes() throws SQLException {
        List<ChannelType> channelTypes = new ArrayList<>();
        Connection conn = Database.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM ChannelType")) {
            while (rs.next()) {
                ChannelType type = new ChannelType();
                type.setChannelTypeID(rs.getInt("ChannelTypeID"));
                type.setName(rs.getString("Name"));
                channelTypes.add(type);
            }
        }
        return channelTypes;
    }

    private static List<EventType> loadEventTypes() throws SQLException {
        List<EventType> eventTypes = new ArrayList<>();
        Connection conn = Database.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM EventType")) {
            while (rs.next()) {
                EventType type = new EventType();
                type.setEventTypeID(rs.getInt("EventTypeID"));
                type.setName(rs.getString("Name"));
                eventTypes.add(type);
            }
        }
        return eventTypes;
    }
}
