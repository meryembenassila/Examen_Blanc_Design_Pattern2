package org.example;

import org.example.activation.FonctionActivation;

import java.util.ArrayList;
import java.util.List;



public class Neurone {

    private FonctionActivation fonctionActivation;
    private double bias;
    private double data;
    private List<Connexion> connexions = new ArrayList<>();

    public Neurone() {
    }

    // Getters et setters
    public double getBias() {
        return bias;
    }

    public void setBias(double bias) {
        this.bias = bias;
    }

    public double getData() {
        return data;
    }

    public void setData(double data) {
        this.data = data;
    }

    public FonctionActivation getFonctionActivation() {
        return fonctionActivation;
    }

    public void setFonctionActivation(FonctionActivation fonctionActivation) {
        this.fonctionActivation = fonctionActivation;
    }

    public List<Connexion> getConnexions() {
        return connexions;
    }

    // Gestion des connexions
    public void addConnexion(Connexion connexion) {
        connexions.add(connexion);
    }

    public void removeConnexion(Connexion connexion) {
        connexions.remove(connexion);
    }

    // Calcul de la sommation pondérée
    public double calculatesommation() {
        double s = 0;

        for (Connexion connexion : connexions) {
            if (connexion.getNeuronedestination() == this) {
                Neurone ne = connexion.getNeuronesource();
                s += ne.getData() * connexion.getPoids();
            }
        }

        return s + this.bias;
    }

    // Calcul et stockage de la sortie du neurone
    public double sortie() {
        this.data = fonctionActivation.activation(calculatesommation());
        return this.data;
    }
}