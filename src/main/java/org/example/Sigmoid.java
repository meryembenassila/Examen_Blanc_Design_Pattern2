package org.example;

public class Sigmoid implements FonctionActivation{
    @Override
    public double functionactivation(double s) {
        double res = 1/(1-Math.exp(-s));
        return res;
    }
}
