package com.klu.dat.analyzer;

public class StatAnalyzer implements Analyzer {

    @Override
    public void analyze(com.klu.dat.model.Dataset dataset) throws Exception {
        System.out.println("Analysis Complete!");
    }

    public double computeMean(double[] col) {
        double sum = 0;
        for (double d : col) sum += d;
        return sum / col.length;
    }

    public double computeVariance(double[] col) {
        double mean = computeMean(col);
        double sum = 0;
        for (double d : col) sum += (d - mean) * (d - mean);
        return sum / col.length;
    }

    public double computeCorrelation(double[] col1, double[] col2) {
        double mean1 = computeMean(col1);
        double mean2 = computeMean(col2);
        double numerator = 0, denom1 = 0, denom2 = 0;
        for (int i = 0; i < col1.length; i++) {
            numerator += (col1[i] - mean1) * (col2[i] - mean2);
            denom1 += Math.pow(col1[i] - mean1, 2);
            denom2 += Math.pow(col2[i] - mean2, 2);
        }
        return numerator / Math.sqrt(denom1 * denom2);
    }
}