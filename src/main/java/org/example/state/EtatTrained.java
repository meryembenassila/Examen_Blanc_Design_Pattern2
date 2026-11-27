package org.example.state;

import org.example.Reseau;

public class EtatTrained implements EtatReseau {

    @Override
    public void fit(Reseau reseau) {
        System.out.println("Le réseau est déjà entraîné");
    }

    @Override
    public void train(Reseau reseau) {
        System.out.println("Le réseau est déjà entraîné");
    }

    @Override
    public double[] predict(Reseau reseau, double[] input) {
        return reseau.calculerPrediction(input);
    }
}