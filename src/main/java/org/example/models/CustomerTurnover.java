package org.example.models;
import java.math.BigDecimal;
public class CustomerTurnover {
    private long customerID;
    private String email;
    private BigDecimal turnover;

    public CustomerTurnover(long customerID, String email, BigDecimal turnover) {
        this.customerID = customerID;
        this.email = email;
        this.turnover = turnover;
    }

    public long getCustomerID() {
        return customerID;
    }

    public void setCustomerID(long customerID) {
        this.customerID = customerID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getTurnover() {
        return turnover;
    }

    public void setTurnover(BigDecimal turnover) {
        this.turnover = turnover;
    }
}
