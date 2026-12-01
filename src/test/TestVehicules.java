package test;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

public class TestVehicules {
    public static void main(String[] args) {
        Vehicule v1 = new Vehicule();
        v1.afficherInfos();
        Vehicule v2 = new Vehicule("imm", "mr", "md", 1.0);
        v2.afficherInfos();
        Vehicule v3 = new Vehicule(v1);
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
        }
}
