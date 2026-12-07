package test;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

public class TestAgence {
    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(10, 5, 10);

        Voiture clio = new Voiture("AA-100-AA", "Renault", "Clio", 45.0, 5, "Essence", false);
        Voiture peugeot = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Diesel", true);
        Moto yamaha = new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689);
        Utilitaire master = new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200);
        VehiculeLuxe classeS = new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0,
                4, "Essence", true, true, new String[]{"WiFi", "Bar"});

        Client dupont = new Particulier("Dupont", "Marie", "P-001", "0601020304", 1995, true);
        Client societe = new Entreprise("Martin", "Paul", "P-002", "0605060708", 1980, "TransLog", "12345678900011");

        System.out.println("--- Ajouts ---");
        System.out.println(agence.ajouterVehicule(clio));
        System.out.println(agence.ajouterVehicule(peugeot));
        System.out.println(agence.ajouterVehicule(yamaha));
        System.out.println(agence.ajouterVehicule(master));
        System.out.println(agence.ajouterVehicule(classeS));
        System.out.println(agence.ajouterClient(dupont));
        System.out.println(agence.ajouterClient(societe));

        System.out.println("--- Doublons (attendu : false, false) ---");
        System.out.println(agence.ajouterVehicule(new Voiture("AA-100-AA", "Fiat", "500", 30.0, 4, "Essence", false)));
        System.out.println(agence.ajouterClient(new Particulier("Autre", "Nom", "P-001", "0600000000", 2000, false)));

        System.out.println("--- Flotte ---");
        agence.afficherFlotte();

        System.out.println("--- Recherches ---");
        System.out.println(agence.rechercherParImmatriculation("aa-222-bb"));
        System.out.println(agence.rechercherParImmatriculation("ZZ-000-ZZ"));
        System.out.println(agence.rechercherClientParPermis("P-002"));
        System.out.println(agence.rechercherClientParPermis("P-999"));

        System.out.println("--- Entretien ---");
        peugeot.rouler(12000);
        agence.afficherVehiculesAEntretenir();
        System.out.println(agence.effectuerEntretien("AA-111-BB"));
        agence.afficherVehiculesAEntretenir();
        System.out.println(agence.effectuerEntretien("ZZ-000-ZZ"));

        System.out.println("--- Location ---");
        ContratLocation contrat = agence.louerVehicule(dupont, clio, 10, 3);
        System.out.println(contrat);
        System.out.printf("Montant : %.2f%n", contrat.calculerMontantTotal());
        agence.afficherVehiculesDisponibles();

        System.out.println("--- Location d'un véhicule déjà loué (attendu : null) ---");
        System.out.println(agence.louerVehicule(societe, clio, 11, 2));

        System.out.println("--- Statistiques avant retour ---");
        agence.afficherStatistiques();

        System.out.println("--- Retour ---");
        System.out.println(agence.retournerVehicule("AA-100-AA"));
        System.out.println(agence.retournerVehicule("AA-100-AA"));
        agence.afficherVehiculesDisponibles();

        System.out.println("--- Statistiques après retour ---");
        agence.afficherStatistiques();

        System.out.println("--- Comptage et catalogue ---");
        agence.compterVehiculesParCategorie();
        agence.afficherCatalogueParCategorie();

        System.out.println("--- Historique ---");
        agence.afficherHistoriqueClient("P-001");
        agence.afficherHistoriqueClient("P-002");

        System.out.println("--- Capacité pleine (attendu : true, false) ---");
        AgenceLocation petite = new AgenceLocation(1, 1, 1);
        System.out.println(petite.ajouterVehicule(clio));
        System.out.println(petite.ajouterVehicule(yamaha));
    }
}