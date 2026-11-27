package org.example.decorator;

import org.example.decorator.ICouche;

public abstract class CoucheDecorator implements ICouche {

    protected ICouche couche;

    public CoucheDecorator(ICouche couche) {
        this.couche = couche;
    }

    @Override
    public abstract double[] calculerSorties();
}