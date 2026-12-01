package test;

import interfaces.Maintenable;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

public class TestVehicules {
    public static void main(String[] args) {
        Vehicule v1 = new Voiture("AB-123-CD", "Renault", "Clio", 35.0, 5, "Essence", false);
        v1.afficherInfos();
        Vehicule v2 = new Moto("XX-111-RR", "BMW", "S100RR", 40.0, 1000);
        v2.afficherInfos();
        Vehicule v3 = new Voiture("AB-123-CD", "Renault", "Mégane", 50.0, 5, "Essence", true);
        v3.afficherInfos();
        v1.rouler(250);
        System.out.println("Après 250km:");
        v1.afficherInfos();

        System.out.println(v1 == v3);
        System.out.println(v3.equals(v1));

        Vehicule[] vs = {v1, v2, v3};
        for (Vehicule v : vs) {
            v.afficherInfos();
        }

        System.out.println(v1.hashCode() == v3.hashCode());

        Vehicule[] flotte = {
                new Voiture("AA-111-BB","Peugeot","308",45.0,5,"Essence",false),
                new Moto("AA-222-BB","Yamaha","MT-07",30.0,689),
                new Utilitaire("AA-333-BB","Renault","Master",60.0,12.0,1200),
                new VehiculeLuxe("AA-444-BB","Mercedes","Classe S",250.0,4,"Essence",true,
                        true, new String[]{"WiFi","Bar"})
        };

        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v;   // downcast explicite
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
            }
        for (Vehicule v : flotte) {
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                if (m.necessiteEntretien()) {
                    System.out.println("Entretien requis : " + v);
                }
            }
        }
}
}
