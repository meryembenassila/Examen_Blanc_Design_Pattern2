package org.example;

import org.example.decorator.ICouche;

import java.util.ArrayList;
import java.util.List;

public class Couche implements ICouche {

    private TypeCouche typeCouche;
    private List<Neurone> neurones = new ArrayList<>();

    public Couche() {
    }
    public void addneuronne(Neurone neurone){
       neurones.add(neurone);
    }
    public void removeneuronne(Neurone neurone){
        neurones.remove(neurone);
    }

    public void setTypeCouche(TypeCouche typeCouche) {
        this.typeCouche = typeCouche;
    }

    public TypeCouche getTypeCouche() {
        return typeCouche;
    }

    public List<Neurone> getNeurones() {
        return neurones;
    }

    public double[] calculerSorties() {
        double[] sorties = new double[neurones.size()];

        for (int i = 0; i < neurones.size(); i++) {
            sorties[i] = neurones.get(i).sortie();
        }

        return sorties;
    }


}
