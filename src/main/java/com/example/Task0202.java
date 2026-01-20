package com.example;

// [B]02.02
public class Task0202 {
    public static double max(double[] a) {
        double m = a[0];
        for (double v : a) if (v > m) m = v;
        return m;
    }
}

