import java.io.BufferedReader;
import java.io.FileReader;
import java.util.TreeMap;
import java.util.Map;

public class ReportFormatter {

    public static void main(String[] args) throws Exception {

        String fileName = args[0];

        int total = 0;
        int successful = 0;
        int failed = 0;

        Map<String, Integer> pages = new TreeMap<>();

        BufferedReader reader = new BufferedReader(
            new FileReader(fileName)
        );

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.trim().split("\\s+");

            String key = parts[0];
            int count = Integer.parseInt(parts[1]);

            if (key.equals("TOTAL_REQUESTS")) {
                total = count;
            } else if (key.equals("STATUS_200")) {
                successful = count;
            } else if (key.equals("STATUS_404")) {
                failed = count;
            } else if (key.startsWith("PAGE_")) {
                String page = key.substring(5);
                pages.put(page, count);
            }
        }

        reader.close();

        System.out.println("\n===== WEB SERVER ANALYTICS =====");
        System.out.println("Total Requests: " + total);
        System.out.println("Successful Requests: " + successful);
        System.out.println("Failed Requests: " + failed);

        System.out.println("\n===== PAGE VISITS =====");

        for (Map.Entry<String, Integer> entry : pages.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
