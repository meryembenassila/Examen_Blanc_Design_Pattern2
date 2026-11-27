package org.example.decorator;

public class AffichageDecorator extends CoucheDecorator {

    public AffichageDecorator(ICouche couche) {
        super(couche);
    }

    @Override
    public double[] calculerSorties() {

        double[] sorties = couche.calculerSorties();
        System.out.println("*************** AffichageDecorator *******************");
        System.out.println("Les sorties de la couche :");

        for (double sortie : sorties) {
            System.out.println(sortie);
        }
        System.out.println("*******************************************************");

        return sorties;
    }
}