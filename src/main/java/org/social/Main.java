package org.social;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        FixedWindowRateLimiter limiter = new FixedWindowRateLimiter(5, 10);

        String user1 = "userA";
        String user2 = "userB";


        for (int i = 1; i <= 7; i++) {
            boolean allowed = limiter.allowRequest(user1);
            System.out.println("Request " + i + " from " + user1 + " -> "
                    + (allowed ? "ALLOWED" : "BLOCKED"));
            Thread.sleep(1000);
        }

        System.out.println("=== Yeni pəncərəni gözləyirik... ===");
        Thread.sleep(10000);

        for (int i = 1; i <= 3; i++) {
            boolean allowed = limiter.allowRequest(user1);
            System.out.println("Request " + i + " from " + user1 + " -> "
                    + (allowed ? "ALLOWED" : "BLOCKED"));
        }


        for (int i = 1; i <= 6; i++) {
            boolean allowed = limiter.allowRequest(user2);
            System.out.println("Request " + i + " from " + user2 + " -> "
                    + (allowed ? "ALLOWED" : "BLOCKED"));
        }
    }
}