package MainApp;

import com.klu.dat.model.*;
import com.klu.dat.analyzer.*;
import com.klu.dat.factory.*;
import com.klu.dat.strategy.*;
import com.klu.dat.io.*;

import java.util.*;
import java.io.*;

public class MainApp {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Dataset dataset = new CSVDataset();
        Analyzer analyzer = AnalyzerFactory.getAnalyzer("stat");

        List<String> report = new ArrayList<>();
        boolean datasetLoaded = false;

        while (true) {
            System.out.println("\n========== DATA ANALYSIS TOOLKIT ==========");
            System.out.println("1. Load Dataset");
            System.out.println("2. Sum / Average (All Columns)");
            System.out.println("3. Variance (All Columns)");
            System.out.println("4. Correlation (Any Two Columns)");
            System.out.println("5. Apply Filter (Any Column)");
            System.out.println("6. Export Report (TXT)");
            System.out.println("7. Export Dataset to CSV");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter CSV file name: ");
                    dataset.load(sc.next());
                    datasetLoaded = true;
                    System.out.println("Dataset loaded successfully!");
                    break;

                case 2:
                    if (!datasetLoaded) break;

                    int cols = dataset.getRows().get(0).length;
                    for (int col = 0; col < cols; col++) {
                        final int index = col;
                        double[] data = dataset.getRows().stream()
                                .mapToDouble(r -> r[index]).toArray();

                        System.out.println("Column " + col +
                                " | Sum: " + new SumAggregation().aggregate(data) +
                                " | Avg: " + new AverageAggregation().aggregate(data));
                    }
                    break;

                case 3:
                    if (!datasetLoaded) break;

                    cols = dataset.getRows().get(0).length;
                    for (int col = 0; col < cols; col++) {
                        final int index = col;
                        double[] data = dataset.getRows().stream()
                                .mapToDouble(r -> r[index]).toArray();

                        System.out.println("Column " + col + " Variance: " +
                                ((StatAnalyzer) analyzer).computeVariance(data));
                    }
                    break;

                case 4:
                    if (!datasetLoaded) break;

                    System.out.print("Enter first column index: ");
                    int c1 = sc.nextInt();
                    System.out.print("Enter second column index: ");
                    int c2 = sc.nextInt();

                    double[] col1 = dataset.getRows().stream()
                            .mapToDouble(r -> r[c1]).toArray();
                    double[] col2 = dataset.getRows().stream()
                            .mapToDouble(r -> r[c2]).toArray();

                    System.out.println("Correlation: " +
                            ((StatAnalyzer) analyzer).computeCorrelation(col1, col2));
                    break;

                case 5:
                    if (!datasetLoaded) break;

                    System.out.print("Enter column index: ");
                    int fcol = sc.nextInt();
                    System.out.print("Enter threshold (>value): ");
                    double threshold = sc.nextDouble();

                    long count = dataset.getRows().stream()
                            .filter(r -> r[fcol] > threshold)
                            .count();

                    System.out.println("Filtered rows count: " + count);
                    break;

                case 6:
                    System.out.print("Enter report file name: ");
                    report.add("Report generated on: " + new Date());
                    ReportWriter.write(sc.next(), report);
                    System.out.println("Report exported!");
                    break;

                case 7:
                    System.out.print("Enter CSV file name: ");
                    ReportWriterCsv.writeCSV(sc.next(), dataset.getRows());
                    System.out.println("CSV exported!");
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
            }
        }
    }
}