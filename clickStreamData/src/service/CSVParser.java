package service;
import model.ClickRecord;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CSVParser {

    public static List<ClickRecord> parseCSV(String filePath) {
        List<ClickRecord> records = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_ZONED_DATE_TIME;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 3) continue;

                String userId = parts[0].trim();
                ZonedDateTime timestamp = ZonedDateTime.parse(parts[1].trim(), formatter);
                String page = parts[2].trim();

                records.add(new ClickRecord(userId, timestamp, page));
            }
        } catch (Exception e) {
            System.err.println("Error reading CSV: " + e.getMessage());
        }

        return records;
    }
}
