package org.example;

import org.example.observer.Observable;
import org.example.observer.Observer;
import org.example.state.EtatConstruction;
import org.example.state.EtatReseau;

import java.util.ArrayList;
import java.util.List;

public class Reseau implements Observable {
    private Couche coucheEntree ;
    private List<Couche> couchescachee;
    private Couche coucheSortie;
    private EtatReseau etat = new EtatConstruction();
    private List<Observer> observers = new ArrayList<>();

    public Reseau() {
        this.coucheEntree = new Couche();
        this.coucheEntree.setTypeCouche(TypeCouche.ENTREE);
        this.coucheSortie = new Couche();
        this.coucheSortie.setTypeCouche(TypeCouche.SORTIE);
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

    public void setEtat(EtatReseau etat) {
        this.etat = etat;
        notifyObservers();
    }

    public void fit() {
        etat.fit(this);
    }

    public void train() {
        etat.train(this);
    }

    public double[] predict(double[] input) {
        return etat.predict(this, input);
    }



    public double[] calculerPrediction(double[] input) {

        if (input.length != coucheEntree.getNeurones().size()) {
            throw new IllegalArgumentException(
                    "La taille du vecteur input est incorrecte"
            );
        }


        for (int i = 0; i < input.length; i++) {
            coucheEntree.getNeurones().get(i).setData(input[i]);
        }

        // Sortie de la couche d'entrée
        double[] sorties = coucheEntree.calculerSorties();

        // Sorties des couches cachées
        for (Couche couche : couchescachee) {
            sorties = couche.calculerSorties();
        }

        // Sortie de la couche de sortie
        sorties = coucheSortie.calculerSorties();

        return sorties;
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(etat.getClass().getSimpleName());
        }
    }
}



