package service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class ReportGenerator {

    public static void generateMarkdownReport(ClickAnalyzer analyzer, String outputPath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {

            writer.write("# Clickstream Analysis Report\n\n");

            writer.write("## Total Clicks Per User\n");
            Map<String, Integer> userClicks = analyzer.getTotalClicksPerUser();
            for (Map.Entry<String, Integer> entry : userClicks.entrySet()) {
                writer.write("- **User " + entry.getKey() + "**: " + entry.getValue() + " clicks\n");
            }

            writer.write("\n## Most Visited Page\n");
            writer.write("- `" + analyzer.getMostVisitedPage() + "`\n");

            writer.write("\n## Average Session Length Per User (in minutes)\n");
            Map<String, Double> sessionLengths = analyzer.getAverageSessionLengths();
            for (Map.Entry<String, Double> entry : sessionLengths.entrySet()) {
                writer.write(String.format("- **User %s**: %.2f mins\n", entry.getKey(), entry.getValue()));
            }

            System.out.println("\n Report successfully generated at: " + outputPath);

        } catch (IOException e) {
            System.err.println("Error writing report: " + e.getMessage());
        }
    }
}
