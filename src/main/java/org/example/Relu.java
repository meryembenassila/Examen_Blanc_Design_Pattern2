package org.example;

public class Relu implements FonctionActivation{
    @Override
    public double activation(double s) {
        return Math.max(0, s);
    }
}
