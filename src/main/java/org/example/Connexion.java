package org.example;

public class Connexion {
    private Neurone neuronesource;
    private Neurone neuronedestination;
    private double poids;

    public Connexion() {

    }

    public Neurone getNeuronesource() {
        return neuronesource;
    }

    public Neurone getNeuronedestination() {
        return neuronedestination;
    }

    public double getPoids() {
        return poids;
    }

    public void setNeuronesource(Neurone neuronesource) {
        this.neuronesource = neuronesource;
    }

    public void setNeuronedestination(Neurone neuronedestination) {
        this.neuronedestination = neuronedestination;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

   }
