package org.example.state;

import org.example.Reseau;

public interface EtatReseau {

    void fit(Reseau reseau);

    void train(Reseau reseau);

    double[] predict(Reseau reseau, double[] input);
}