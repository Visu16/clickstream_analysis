//package clickStreamData;

import model.ClickRecord;
import service.CSVParser;
import service.ClickAnalyzer;
import service.ReportGenerator;

import java.io.File;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create report directory if it doesn't exist
        File reportDir = new File("src/report");
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }

        String csvPath = "C:/Users/vishv/Downloads/clickstream2.csv";
        List<ClickRecord> records = CSVParser.parseCSV(csvPath);
        String reportFilePath = "report/clickstream_report.md";

        if (records == null || records.isEmpty()) {
            System.out.println("No data found in CSV.");
            return;
        }

        ClickAnalyzer analyzer = new ClickAnalyzer(records);
        analyzer.printTotalClicksPerUser();
        analyzer.printMostVisitedPage();
        analyzer.printAverageSessionLength();

        ReportGenerator.generateMarkdownReport(analyzer, reportFilePath);
    }
}
