package org.example.decorator;


public class TimingDecorator extends CoucheDecorator {

    public TimingDecorator(ICouche couche) {
        super(couche);
    }

    @Override
    public double[] calculerSorties() {

        long debut = System.nanoTime();

        double[] sorties = couche.calculerSorties();

        long fin = System.nanoTime();
        System.out.println("*************** TimingDecorator *******************");
        System.out.println(
                "Temps d'execution : " +
                        (fin - debut) / 1_000_000.0 + " ms"
        );

        System.out.println("*************************************************");
        return sorties;
    }
}