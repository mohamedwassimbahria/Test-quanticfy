package org.example.models;
import java.sql.Timestamp;

public class CustomerEvent {
    private long eventID;
    private long clientEventID;
    private Timestamp insertDate;

    public long getEventID() {
        return eventID;
    }

    public void setEventID(long eventID) {
        this.eventID = eventID;
    }

    public long getClientEventID() {
        return clientEventID;
    }

    public void setClientEventID(long clientEventID) {
        this.clientEventID = clientEventID;
    }

    public Timestamp getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(Timestamp insertDate) {
        this.insertDate = insertDate;
    }
}
