package service;

import model.Issue;
import java.io.*;

public class CSVStorage {

    private static final String FILE = "issues.csv";

    public static void save() {

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {

            for (Issue i : DataStore.issues) {

                pw.println(
                        i.id + "," +
                        i.description + "," +
                        i.status + "," +
                        i.reportedBy + "," +
                        i.assignedTo
                );
            }

        } catch (Exception e) {
            System.out.println("Save Error");
        }
    }

    public static void load() {

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                if (d.length < 5) continue;

                Issue i = new Issue(
                        Integer.parseInt(d[0]),
                        d[1],
                        d[3]
                );

                i.status = d[2];
                i.assignedTo = d[4];

                DataStore.issues.add(i);
            }

        } catch (Exception e) {
            System.out.println("No CSV data found");
        }
    }
}