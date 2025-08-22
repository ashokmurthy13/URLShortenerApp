package net.ramp.tech.dto;

public class CreateShortUrlRequest {

    private String longUrl;
    private long expiryTime;

    public CreateShortUrlRequest() {
    }

    public CreateShortUrlRequest(String longUrl, int expiryTime) {
        this.longUrl = longUrl;
        this.expiryTime = expiryTime;
    }

    public String getLongUrl() {
        return longUrl;
    }

    public void setLongUrl(String longUrl) {
        this.longUrl = longUrl;
    }

    public long getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(long expiryTime) {
        this.expiryTime = expiryTime;
    }
}
