
# URL Shortener App



## API details

### 1. Create Short URL API

    POST /v1/shorturl/create
    
Request Payload

```json
{
  "longUrl" : "https://console.cloud.google.com/sql/instances/create;engine=MySQL?hl=en-au&inv=1&invt=Ab5FSw&project=long-ratio-468413-p2"
}
```
Response Payload
```json
{
    "shortUrl": "https://urs.ly/iPRKbrj",
    "expiryTime": 1755533214482
}
```

### 2. Redirect URL API

    GET /v1/shorturl/{shortCode}

    - Redirects to the original long URL


## 3rd party libs used

- Sqids (formerly HashIds) https://sqids.org/
- Sqids (pronounced "squids") is an open-source library that lets you generate short unique identifiers from numbers.
- These IDs are URL-safe, can encode several numbers, and do not contain common profanity words.

