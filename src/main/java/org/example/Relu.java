package org.example;

public class Relu implements FonctionActivation{
    @Override
    public double functionactivation(double s) {
        if(s>=0) return s;
        return 0;
    }
}
