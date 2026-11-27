package org.example.state;

import org.example.Reseau;

public class EtatConstruction implements EtatReseau {

    @Override
    public void fit(Reseau reseau) {
        System.out.println("Passage vers Training");
        reseau.setEtat(new EtatTraining());
    }

    @Override
    public void train(Reseau reseau) {
        throw new IllegalStateException(
                "Il faut appeler fit() avant train()"
        );
    }

    @Override
    public double[] predict(Reseau reseau, double[] input) {
        throw new IllegalStateException(
                "Le réseau n'est pas encore entraîné"
        );
    }
}