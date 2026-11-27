package org.example;

import java.util.ArrayList;
import java.util.List;

public class Reseau {
    private Couche coucheEntree ;
    private List<Couche> couchescachee;
    private Couche coucheSortie;

    public Reseau() {
        this.coucheEntree = new Couche();
        this.coucheEntree.setTypeCouche(TypeCouche.ENTREE);
        this.coucheSortie = new Couche();
        this.coucheEntree.setTypeCouche(TypeCouche.SORTIE);
       this.couchescachee=new ArrayList<>();
    }

    public Couche getCoucheEntree() {
        return coucheEntree;
    }

    public List<Couche> getCouchescachee() {
        return couchescachee;
    }

    public Couche getCoucheSortie() {
        return coucheSortie;
    }

    public void addcouchecachee(Couche couche){
        if(couche.getTypeCouche().equals(TypeCouche.CACHE)){
        couchescachee.add(couche);}
        else {
            System.out.println("on ne peut pas ajouter une couche non cahée");
        }
    }

    public void removecouchecachee(Couche couche){
        couchescachee.remove(couche);
    }

    public double[] predict(double[] input) {
        if (input.length != coucheEntree.getNeurones().size()) {
            throw new IllegalArgumentException("La taille du vecteur input est incorrecte");
        }

        for (int i = 0; i < input.length; i++) {
            coucheEntree.getNeurones().get(i).setData(input[i]);
        }

       // sortie de la couche entrée
        double[] sorties = coucheEntree.calculerSorties();

        // sortie des couches cachées
        for (Couche couche : couchescachee) {
            sorties = couche.calculerSorties();
        }

        // sorties de la couche de sortie
        sorties = coucheSortie.calculerSorties();


        return sorties;
    }


}
