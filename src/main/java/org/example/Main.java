package org.example;


import org.example.activation.*;
import org.example.decorator.AffichageDecorator;
import org.example.decorator.ICouche;
import org.example.decorator.TimingDecorator;
import org.example.observer.Dashboard;

public class Main {

    public static void main(String[] args) {
//-------------------1/modele----------------------------------------
        // 1.  réseau
        Reseau reseau = new Reseau();

        // 2. couche d'entrée (3 neurones)
        for (int i = 0; i < 3; i++) {
            Neurone n = new Neurone();
            n.setFonctionActivation(new Identite());
            n.setData(0);
            reseau.getCoucheEntree().addneuronne(n);
        }

        // 3. couche cachée (5 neurones)
        Couche cachee = new Couche();
        cachee.setTypeCouche(TypeCouche.CACHE);

        for (int i = 0; i < 5; i++) {
            Neurone n = new Neurone();
            n.setBias(0.1);
            n.setFonctionActivation(new Sigmoid());
            cachee.addneuronne(n);
        }

        reseau.addcouchecachee(cachee);

        // 4. couche de sortie (2 neurones)
        for (int i = 0; i < 2; i++) {
            Neurone n = new Neurone();
            n.setBias(0.1);
            n.setFonctionActivation(new Sigmoid());
            reseau.getCoucheSortie().addneuronne(n);
        }

        // 5. connexions entre entrée et couche cachée
        for (Neurone source : reseau.getCoucheEntree().getNeurones()) {
            for (Neurone destination : cachee.getNeurones()) {
                Connexion c = new Connexion();
                c.setNeuronesource(source);
                c.setNeuronedestination(destination);
                c.setPoids(0.5);
                destination.addConnexion(c);
            }
        }

        // 6. connexions entre couche cachée et sortie
        for (Neurone source : cachee.getNeurones()) {
            for (Neurone destination : reseau.getCoucheSortie().getNeurones()) {
                Connexion c = new Connexion();
                c.setNeuronesource(source);
                c.setNeuronedestination(destination);
                c.setPoids(0.4);
                destination.addConnexion(c);
            }
        }

        // 7. Prédiction
     /*   double[] input = {1.0, 0.5, 0.8};

        double[] resultat = reseau.predict(input);


        System.out.println("Résultats de la prédiction :");

        for (int i = 0; i < resultat.length; i++) {
            System.out.println("Neurone de sortie " + (i + 1) + " : " + resultat[i]);
        }*/

//-------------------2/strategy pattern :activation ----------------------------------------
        Neurone n1 = new Neurone();
        System.out.println("****** Fonction D'activation Sigmoid *****");
        n1.setFonctionActivation(new Sigmoid());
        System.out.println( n1.getFonctionActivation().activation(13));
        System.out.println("******* Fonction D'activation Relu ******");
        n1.setFonctionActivation(new Relu());
        System.out.println( n1.getFonctionActivation().activation(13));
        System.out.println("******* Fonction D'activation Identité ******");
        n1.setFonctionActivation(new Identite());
        System.out.println( n1.getFonctionActivation().activation(13));

//-------------------3/adapter pattern :activation ----------------------------------------
        Neurone n2 = new Neurone();
        ActivationAdapter activationAdapter = new ActivationAdapter();
        activationAdapter.setAncienneActivation(new AncienneRelu());
        n2.setFonctionActivation(activationAdapter);
        System.out.println("******* Fonction D'activation Ancien RELU ******");
        System.out.println( n2.getFonctionActivation().activation(13));

        //-------------------4/state pattern  ----------------------------------------
    /*    System.out.println("===== ETAT CONSTRUCTION =====");
        try {
            reseau.predict(new double[]{1.0, 0.5, 0.8});
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n===== PASSAGE A TRAINING =====");
        reseau.fit();

        System.out.println("\n===== ENTRAINEMENT =====");
        reseau.train();

        System.out.println("\n===== ETAT TRAINED =====");

        double[] input2 = {1.0, 0.5, 0.8};

        double[] resultat2 = reseau.predict(input2);

        System.out.println("Résultats de la prédiction :");
        for (int i = 0; i < resultat2.length; i++) {
            System.out.println(
                    "Neurone de sortie " + (i + 1) + " : " + resultat2[i]
            );
        }
*/
        //-------------------4/state observer  ----------------------------------------
        Dashboard dashboard = new Dashboard();

        reseau.addObserver(dashboard);

        reseau.fit();
        reseau.train();

        //-------------------5/state decorateur  ----------------------------------------

        ICouche couche = new Couche();

        couche = new AffichageDecorator(couche);

        couche = new TimingDecorator(couche);

         couche.calculerSorties();



    }




}