package net.ramp.tech.service;

import net.ramp.tech.dto.CreateShortUrlRequest;
import net.ramp.tech.dto.CreateShortUrlResponse;
import net.ramp.tech.entity.UrlDetails;
import net.ramp.tech.repo.CRUDRepository;
import net.ramp.tech.util.ShortCodeGenerator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.time.Duration;

@Service
public class URLShortenerService {

    @Value("${base.domain}")
    private String baseDomain;

    private final CRUDRepository repository;
    private final RedisTemplate<String, String> redisTemplate;

    public URLShortenerService(CRUDRepository repository, RedisTemplate<String, String> redisTemplate) {
        this.repository = repository;
        this.redisTemplate = redisTemplate;
    }

    @Transactional
    public CreateShortUrlResponse createShortUrl(CreateShortUrlRequest request) {
        long now = System.currentTimeMillis();
        long expiryTime = request.getExpiryTime() > 0 ? request.getExpiryTime() : now + (7 * 24 * 60 * 60 * 1000);

        UrlDetails entity = new UrlDetails();
        entity.setLongUrl(request.getLongUrl());
        entity.setExpiryTime(expiryTime);
        entity.setCreationTime(now);
        entity.setModifiedTime(now);
        UrlDetails saved = repository.save(entity);

        String shortCode = ShortCodeGenerator.generateShortCode(saved.getId());
        saved.setShortCode(shortCode);
        saved.setModifiedTime(now);
        repository.save(saved);

        String cacheKey = "urls::" + shortCode;
        redisTemplate.opsForValue().set(cacheKey, saved.getLongUrl(), Duration.ofHours(1));

        CreateShortUrlResponse resp = new CreateShortUrlResponse();
        resp.setShortUrl(baseDomain + saved.getShortCode());
        resp.setExpiryTime(expiryTime);

        return resp;
    }

    public ResponseEntity<Object> redirectUrl(String shortCode) {
        String cacheKey = "urls::" + shortCode;
        String longUrl = redisTemplate.opsForValue().get(cacheKey);

        if(longUrl != null) {
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(longUrl))
                    .build();
        }

        UrlDetails urlDetails = repository.findByShortCode(shortCode);
        if (urlDetails == null || (urlDetails.getExpiryTime() != null && urlDetails.getExpiryTime() < System.currentTimeMillis())) {
            return ResponseEntity.status(HttpStatus.GONE).build();
        }

        redisTemplate.opsForValue().set(cacheKey, urlDetails.getLongUrl(), Duration.ofHours(1));

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(urlDetails.getLongUrl()))
                .build();
    }
}
