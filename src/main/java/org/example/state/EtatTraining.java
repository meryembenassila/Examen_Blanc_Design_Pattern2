package org.example.state;

import org.example.Reseau;

public class EtatTraining implements EtatReseau {

    @Override
    public void fit(Reseau reseau) {
        System.out.println("Le réseau est déjà en Training");
    }

    @Override
    public void train(Reseau reseau) {

        System.out.println("Entraînement en cours...");



        System.out.println("Entraînement terminé");

        reseau.setEtat(new EtatTrained());
    }

    @Override
    public double[] predict(Reseau reseau, double[] input) {
        throw new IllegalStateException(
                "Le réseau est en cours d'entraînement"
        );
    }
}