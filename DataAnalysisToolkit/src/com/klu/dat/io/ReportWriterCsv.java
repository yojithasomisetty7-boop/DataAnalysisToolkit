package com.klu.dat.io;

import java.io.*;
import java.util.*;

public class ReportWriterCsv {

    /**
     * Writes numeric dataset rows into a CSV file
     */
    public static void writeCSV(String fileName, List<double[]> rows) throws IOException {

        BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));

        // Write header
        if (!rows.isEmpty()) {
            int cols = rows.get(0).length;
            for (int i = 0; i < cols; i++) {
                bw.write("Col" + i);
                if (i < cols - 1) bw.write(",");
            }
            bw.newLine();
        }

        // Write data rows
        for (double[] row : rows) {
            for (int i = 0; i < row.length; i++) {
                bw.write(String.valueOf(row[i]));
                if (i < row.length - 1) bw.write(",");
            }
            bw.newLine();
        }

        bw.close();
    }
}
