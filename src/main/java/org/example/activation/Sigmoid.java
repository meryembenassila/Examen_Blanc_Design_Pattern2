package org.example.activation;

public class Sigmoid implements FonctionActivation {
    @Override
    public double activation(double s) {
        double res = 1/(1-Math.exp(-s));
        return res;
    }
}
