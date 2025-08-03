package service;

import model.ClickRecord;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.*;

public class ClickAnalyzer {

    private final List<ClickRecord> records;

    public ClickAnalyzer(List<ClickRecord> records) {
        this.records = records;
    }

    public Map<String, Integer> getTotalClicksPerUser() {
        Map<String, Integer> clicksPerUser = new HashMap<>();
        for (ClickRecord record : records) {
            clicksPerUser.put(record.getUserId(),
                    clicksPerUser.getOrDefault(record.getUserId(), 0) + 1);
        }
        return clicksPerUser;
    }

    public String getMostVisitedPage() {
        Map<String, Integer> pageCount = new HashMap<>();
        for (ClickRecord record : records) {
            pageCount.put(record.getPage(),
                    pageCount.getOrDefault(record.getPage(), 0) + 1);
        }

        return pageCount.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No pages");
    }

    public Map<String, Double> getAverageSessionLengths() {
        Map<String, List<ClickRecord>> grouped = new HashMap<>();

        for (ClickRecord record : records) {
            grouped.computeIfAbsent(record.getUserId(), k -> new ArrayList<>()).add(record);
        }

        Map<String, Double> sessionLengths = new HashMap<>();

        for (Map.Entry<String, List<ClickRecord>> entry : grouped.entrySet()) {
            List<ClickRecord> userClicks = entry.getValue();
            if (userClicks.size() < 2) {
                sessionLengths.put(entry.getKey(), 0.0);
                continue;
            }

            userClicks.sort(Comparator.comparing(ClickRecord::getTimestamp));
            ZonedDateTime start = userClicks.get(0).getTimestamp();
            ZonedDateTime end = userClicks.get(userClicks.size() - 1).getTimestamp();
            Duration duration = Duration.between(start, end);
            double minutes = duration.toMinutes();
            sessionLengths.put(entry.getKey(), minutes);
        }

        return sessionLengths;
    }

    // Optional: for CLI debug
    public void printTotalClicksPerUser() {
        System.out.println("\n Total Clicks Per User:");
        getTotalClicksPerUser().forEach((user, count) ->
                System.out.println("- " + user + ": " + count + " clicks"));
    }

    public void printMostVisitedPage() {
        System.out.println("\n Most Visited Page: " + getMostVisitedPage());
    }

    public void printAverageSessionLength() {
        System.out.println("\n Average Session Length Per User (in minutes):");
        getAverageSessionLengths().forEach((user, mins) ->
                System.out.printf("- %s: %.2f mins%n", user, mins));
    }
}
