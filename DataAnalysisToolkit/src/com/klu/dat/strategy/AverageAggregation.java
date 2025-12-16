package com.klu.dat.strategy;

public class AverageAggregation implements AggregationMode {

    @Override
    public double aggregate(double[] values) {
        double sum = 0;
        for (double v : values) sum += v;
        return sum / values.length;
    }
}