import java.io.*;
import java.util.*;

public class DatabaseConnection {
    private static final String CSV_FILE = "sales_data.csv";
    private static final String HEADER = "OrderID,CustomerName,Product,Quantity,TotalPrice,DeliveryStatus";

    public static void initializeDatabase() {
        File file = new File(CSV_FILE);
        if (!file.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
                pw.println(HEADER);
                // Sample data
                pw.println("ORD001,Juan dela Cruz,Laptop,1,45000.00,Delivered");
                pw.println("ORD002,Maria Santos,Mouse,3,1500.00,Pending");
                pw.println("ORD003,Pedro Reyes,Keyboard,2,3000.00,In Transit");
                pw.println("ORD004,Ana Gomez,Monitor,1,12000.00,Pending");
                pw.println("ORD005,Jose Bautista,Headset,5,7500.00,Delivered");
            } catch (IOException e) {
                System.err.println("Error initializing database: " + e.getMessage());
            }
        }
    }

    public static List<String[]> getAllRecords() {
        List<String[]> records = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    records.add(line.split(",", -1));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading records: " + e.getMessage());
        }
        return records;
    }

    public static boolean addRecord(String[] record) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE, true))) {
            pw.println(String.join(",", record));
            return true;
        } catch (IOException e) {
            System.err.println("Error adding record: " + e.getMessage());
            return false;
        }
    }

    public static boolean updateRecord(String orderId, String[] updatedRecord) {
        List<String[]> records = getAllRecords();
        boolean found = false;
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            pw.println(HEADER);
            for (String[] rec : records) {
                if (rec[0].equals(orderId)) {
                    pw.println(String.join(",", updatedRecord));
                    found = true;
                } else {
                    pw.println(String.join(",", rec));
                }
            }
        } catch (IOException e) {
            System.err.println("Error updating record: " + e.getMessage());
            return false;
        }
        return found;
    }

    public static boolean deleteRecord(String orderId) {
        List<String[]> records = getAllRecords();
        boolean found = false;
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            pw.println(HEADER);
            for (String[] rec : records) {
                if (rec[0].equals(orderId)) {
                    found = true;
                } else {
                    pw.println(String.join(",", rec));
                }
            }
        } catch (IOException e) {
            System.err.println("Error deleting record: " + e.getMessage());
            return false;
        }
        return found;
    }

    public static String[] findRecord(String orderId) {
        for (String[] rec : getAllRecords()) {
            if (rec[0].equals(orderId)) return rec;
        }
        return null;
    }

    public static boolean orderIdExists(String orderId) {
        return findRecord(orderId) != null;
    }

    public static String generateOrderId() {
        List<String[]> records = getAllRecords();
        int max = 0;
        for (String[] rec : records) {
            try {
                int num = Integer.parseInt(rec[0].replace("ORD", ""));
                if (num > max) max = num;
            } catch (NumberFormatException ignored) {}
        }
        return String.format("ORD%03d", max + 1);
    }
}
