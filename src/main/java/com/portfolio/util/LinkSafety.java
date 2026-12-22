package com.portfolio.util;

import org.springframework.stereotype.Component;

@Component("linkSafety")
public class LinkSafety {

    public boolean isSafeHttpUrl(String url) {
        if (url == null) {
            return false;
        }
        String value = url.trim();
        if (value.isEmpty()) {
            return false;
        }
        String lower = value.toLowerCase();
        if (lower.startsWith("http://") || lower.startsWith("https://")) {
            return true;
        }
        if (value.startsWith("/") && !value.startsWith("//")) {
            return true;
        }
        return value.startsWith("#");
    }
}
