package org.example.activation;

public class ActivationAdapter implements FonctionActivation {

    private AncienneActivation ancienneActivation;

    public void setAncienneActivation(AncienneActivation ancienneActivation) {
        this.ancienneActivation = ancienneActivation;
    }

    @Override
    public double activation(double s) {
        return ancienneActivation.calculer(s);
    }
}
