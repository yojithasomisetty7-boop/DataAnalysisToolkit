package com.klu.dat.io;

import java.io.*;
import java.util.*;

public class ReportWriter {
    public static void write(String file, List<String> lines) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(file));
        for (String line : lines) {
            bw.write(line);
            bw.newLine();
        }
        bw.close();
    }
}