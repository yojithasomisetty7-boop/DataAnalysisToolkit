package com.klu.dat.model;

import java.util.*;
import java.io.*;

public abstract class Dataset {
    protected List<double[]> rows = new ArrayList<>();

    public abstract void load(String file) throws Exception;

    public List<double[]> getRows() {
        return rows;
    }
}