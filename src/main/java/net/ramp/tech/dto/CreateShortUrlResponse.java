package net.ramp.tech.dto;

public class CreateShortUrlResponse {

    private String shortUrl;
    private long expiryTime;

    public CreateShortUrlResponse() {
    }

    public CreateShortUrlResponse(String shortUrl, int expiryTime) {
        this.shortUrl = shortUrl;
        this.expiryTime = expiryTime;
    }

    public String getShortUrl() {
        return shortUrl;
    }

    public void setShortUrl(String shortUrl) {
        this.shortUrl = shortUrl;
    }

    public long getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(long expiryTime) {
        this.expiryTime = expiryTime;
    }
}
