package net.ramp.tech.util;

import org.sqids.Sqids;

import java.util.List;

public class ShortCodeGenerator {

    private static final Sqids sqids = Sqids.builder()
            .alphabet("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ")
            .minLength(7)
            .build();

    public static String generateShortCode(long id) {
        return sqids.encode(List.of(id));
    }

    public static long decode(String shortCode) {
        return sqids.decode(shortCode).get(0);
    }
}
