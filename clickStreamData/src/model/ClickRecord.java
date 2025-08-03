package model;

import java.time.ZonedDateTime;

public class ClickRecord {
    private String userId;
    private ZonedDateTime timestamp;
    private String page;

    public ClickRecord(String userId, ZonedDateTime timestamp, String page) {
        this.userId = userId;
        this.timestamp = timestamp;
        this.page = page;
    }

    public String getUserId() {
        return userId;
    }

    public ZonedDateTime getTimestamp() {
        return timestamp;
    }

    public String getPage() {
        return page;
    }
}
