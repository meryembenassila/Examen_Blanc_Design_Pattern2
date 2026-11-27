package org.example.observer;

public class Dashboard implements Observer{
    @Override
    public void update(String nouvelEtat) {
        System.out.println(
                "Dashboard : le réseau est maintenant en état " + nouvelEtat
        );
    }
}
