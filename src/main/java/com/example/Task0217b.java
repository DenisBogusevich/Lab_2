package com.example;

// [B]02.17b
public class Task0217b {
    public static double sum(double x, double eps) {
        double s = 0.0;
        int k = 0;
        while (true) {
            double term = Math.pow(x, 2 * k + 1) / (2 * k + 1);
            if (Math.abs(term) > eps) break;
            s += term;
            k++;
        }
        return s;
    }
}
