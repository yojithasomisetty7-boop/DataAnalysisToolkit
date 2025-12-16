package com.klu.dat.strategy;

public class SumAggregation implements AggregationMode {

    @Override
    public double aggregate(double[] values) {
        double sum = 0;
        for (double v : values) sum += v;
        return sum;
    }
}