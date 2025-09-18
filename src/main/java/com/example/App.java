
package com.example;
import java.io.*;
import java.util.*;

public class App {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\sabin\\Documents\\Java\\Day-1\\maven-csv-reader\\src\\main\\resources\\data.csv";
        List<Map<String, String>> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            String[] headers = line.split(","); // first row = column names

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                Map<String, String> rowMap = new HashMap<>();
                for (int i = 0; i < headers.length; i++) {
                    rowMap.put(headers[i], values[i]);
                }
                data.add(rowMap);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- Print using for loop (for i) ---
       
        if (!data.isEmpty()) {
            // Define column order
            String[] columnOrder = {"id", "firstname", "middlename", "lastname"};
            
            // Print header row
            for (String header : columnOrder) {
                System.out.printf("%-15s", header);
            }
            System.out.println("\n" );  // Separator line

            // Print data rows using for loop
            for (int i = 0; i < data.size(); i++) {
                Map<String, String> row = data.get(i);
                for (String header : columnOrder) {
                    System.out.printf("%-15s", row.get(header));
                }
                System.out.println();
            }
        }

        
    }
}
