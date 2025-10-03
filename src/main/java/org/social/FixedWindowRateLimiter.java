package org.social;

import java.util.HashMap;
import java.util.Map;

public class FixedWindowRateLimiter {
    private final int maxRequests;
    private final int windowSizeInSeconds;


    private static class UserRequestInfo {
        long windowStart;
        int requestCount;
    }

    private final Map<String, UserRequestInfo> userRequests = new HashMap<>();

    public FixedWindowRateLimiter(int maxRequests, int windowSizeInSeconds) {
        this.maxRequests = maxRequests;
        this.windowSizeInSeconds = windowSizeInSeconds;
    }

    public boolean allowRequest(String userId) {
        long currentTime = System.currentTimeMillis() / 1000; // saniyə ilə
        long currentWindow = currentTime / windowSizeInSeconds;

        UserRequestInfo info = userRequests.getOrDefault(userId, new UserRequestInfo());


        if (info.windowStart != currentWindow) {
            info.windowStart = currentWindow;
            info.requestCount = 0;
        }

        if (info.requestCount < maxRequests) {
            info.requestCount++;
            userRequests.put(userId, info);
            return true;
        } else {
            return false;
        }
    }
}
