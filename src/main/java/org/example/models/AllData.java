package org.example.models;
import java.util.List;

public class AllData {
    private List<Customer> customers;
    private List<CustomerData> customerData;
    private List<CustomerEvent> customerEvents;
    private List<CustomerEventData> customerEventData;
    private List<Content> contents;
    private List<ContentPrice> contentPrices;
    private List<ChannelType> channelTypes;
    private List<EventType> eventTypes;

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<CustomerData> getCustomerData() {
        return customerData;
    }

    public void setCustomerData(List<CustomerData> customerData) {
        this.customerData = customerData;
    }

    public List<CustomerEvent> getCustomerEvents() {
        return customerEvents;
    }

    public void setCustomerEvents(List<CustomerEvent> customerEvents) {
        this.customerEvents = customerEvents;
    }

    public List<CustomerEventData> getCustomerEventData() {
        return customerEventData;
    }

    public void setCustomerEventData(List<CustomerEventData> customerEventData) {
        this.customerEventData = customerEventData;
    }

    public List<Content> getContents() {
        return contents;
    }

    public void setContents(List<Content> contents) {
        this.contents = contents;
    }

    public List<ContentPrice> getContentPrices() {
        return contentPrices;
    }

    public void setContentPrices(List<ContentPrice> contentPrices) {
        this.contentPrices = contentPrices;
    }

    public List<ChannelType> getChannelTypes() {
        return channelTypes;
    }

    public void setChannelTypes(List<ChannelType> channelTypes) {
        this.channelTypes = channelTypes;
    }

    public List<EventType> getEventTypes() {
        return eventTypes;
    }

    public void setEventTypes(List<EventType> eventTypes) {
        this.eventTypes = eventTypes;
    }

}
