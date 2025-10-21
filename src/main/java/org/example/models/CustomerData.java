package org.example.models;

import java.sql.Timestamp;

public class CustomerData {
    private long customerDataID;
    private long customerID;
    private int channelTypeID;
    private String channelValue;  // String, OK
    private Timestamp insertDate;

    public long getCustomerDataID() {
        return customerDataID;
    }

    public void setCustomerDataID(long customerDataID) {
        this.customerDataID = customerDataID;
    }

    public long getCustomerID() {
        return customerID;
    }

    public void setCustomerID(long customerID) {
        this.customerID = customerID;
    }

    public int getChannelTypeID() {
        return channelTypeID;
    }

    public void setChannelTypeID(int channelTypeID) {
        this.channelTypeID = channelTypeID;
    }

    public String getChannelValue() {
        return channelValue;  // retourne bien un String
    }

    public void setChannelValue(String channelValue) {
        this.channelValue = channelValue;  // assignation correcte
    }

    public Timestamp getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(Timestamp insertDate) {
        this.insertDate = insertDate;
    }
}
