package org.example;


public class Main {

    public static void main(String[] args) {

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
        double[] input = {1.0, 0.5, 0.8};

        double[] resultat = reseau.predict(input);


        System.out.println("Résultats de la prédiction :");

        for (int i = 0; i < resultat.length; i++) {
            System.out.println("Neurone de sortie " + (i + 1) + " : " + resultat[i]);
        }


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


        Neurone n2 = new Neurone();
        ActivationAdapter activationAdapter = new ActivationAdapter();
        activationAdapter.setAncienneActivation(new AncienneRelu());
        n2.setFonctionActivation(activationAdapter);
        System.out.println("******* Fonction D'activation Ancien RELU ******");
        System.out.println( n2.getFonctionActivation().activation(13));


    }




}