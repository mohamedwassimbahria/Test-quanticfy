package org.example.models;
import java.sql.Timestamp;

public class Customer {
    private long customerID;
    private String clientCustomerID;
    private Timestamp insertDate;
    private String email;

    public long getCustomerID() {
        return customerID;
    }

    public void setCustomerID(long customerID) {
        this.customerID = customerID;
    }

    public String getClientCustomerID() {
        return clientCustomerID;
    }

    public void setClientCustomerID(String clientCustomerID) {
        this.clientCustomerID = clientCustomerID;
    }

    public Timestamp getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(Timestamp insertDate) {
        this.insertDate = insertDate;
    }
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}