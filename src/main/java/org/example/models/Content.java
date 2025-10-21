package org.example.models;
import java.sql.Timestamp;

public class Content {
    private int contentID;
    private long clientContentID;
    private Timestamp insertDate;

    public int getContentID() {
        return contentID;
    }

    public void setContentID(int contentID) {
        this.contentID = contentID;
    }

    public long getClientContentID() {
        return clientContentID;
    }

    public void setClientContentID(long clientContentID) {
        this.clientContentID = clientContentID;
    }

    public Timestamp getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(Timestamp insertDate) {
        this.insertDate = insertDate;
    }
}
