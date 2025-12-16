package com.klu.dat.analyzer;

import com.klu.dat.model.Dataset;

public interface Analyzer {
    void analyze(Dataset dataset) throws Exception;
}