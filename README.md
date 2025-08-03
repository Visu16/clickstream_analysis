# Clickstream Data Analysis

This Java project analyzes website clickstream data stored in a CSV file. It provides insights like:
- Total clicks per user
- Most visited page
- Average session length per user

---

## Requirements

- Java JDK 23
- IntelliJ IDEA
- Laptop or PC
- CSV file with ISO Zoned timestamps.

## How to Run

1. Place your .csv file path in main code String csvPath.
3. Compile & run Mian.java from IntelliJ.

## CSV Format

userId,timestamp,page
user1,2025-07-25T09:00:00+05:30[Asia/Kolkata],/home

1. Timestamp must be in ISO Zoned DATE_TIME format.
2. We have used dummy data generated file from google.


# Sample output

Clickstream Analysis Report

## Total Clicks Per User
- **User user1**: 14 clicks
- **User user2**: 10 clicks
- **User user5**: 6 clicks
- **User user3**: 8 clicks
- **User user4**: 12 clicks

## Most Visited Page
- /dashboard

## Average Session Length Per User (in minutes)
- **User user1**: 409.00 mins
- **User user2**: 524.00 mins
- **User user5**: 392.00 mins
- **User user3**: 534.00 mins
- **User user4**: 560.00 mins

Report successfully generated at: report/clickstream_report.md
