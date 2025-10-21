package org.example.models;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class ContentPrice {
    private int contentPriceID;
    private int contentID;
    private BigDecimal price;
    private String currency;
    private Timestamp insertDate;

    public int getContentPriceID() {
        return contentPriceID;
    }

    public void setContentPriceID(int contentPriceID) {
        this.contentPriceID = contentPriceID;
    }

    public int getContentID() {
        return contentID;
    }

    public void setContentID(int contentID) {
        this.contentID = contentID;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Timestamp getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(Timestamp insertDate) {
        this.insertDate = insertDate;
    }
}
