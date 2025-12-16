package com.klu.dat.model;

import java.io.*;
import java.util.*;

public class CSVDataset extends Dataset {

    @Override
    public void load(String file) throws Exception {

        rows.clear();
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        // Skip header
        br.readLine();

        while ((line = br.readLine()) != null) {

            // Split by comma OR tab
            String[] tokens = line.trim().split("[,\t]");

            double[] row = new double[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                row[i] = Double.parseDouble(tokens[i].trim());
            }

            rows.add(row);
        }

        br.close();
    }
}
