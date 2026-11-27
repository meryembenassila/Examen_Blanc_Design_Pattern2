package org.example;

public class AncienneRelu implements  AncienneActivation {
    public double calculer(double x) {
        return Math.max(0, x);
    }
}