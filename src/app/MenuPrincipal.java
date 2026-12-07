package app;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

import java.util.Scanner;

public class MenuPrincipal {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(20, 20, 50);
        remplirDemo(agence);

        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1 -> ajouterVehicule(agence);
                case 2 -> ajouterClient(agence);
                case 3 -> louer(agence);
                case 4 -> {
                    String immat = lireTexte("Immatriculation : ");
                    System.out.println(agence.retournerVehicule(immat) ? "Véhicule retourné." : "Aucun contrat en cours pour ce véhicule.");
                }
                case 5 -> agence.afficherFlotte();
                case 6 -> agence.afficherVehiculesDisponibles();
                case 7 -> agence.afficherVehiculesAEntretenir();
                case 8 -> {
                    String immat = lireTexte("Immatriculation : ");
                    System.out.println(agence.effectuerEntretien(immat) ? "Entretien effectué." : "Entretien impossible (véhicule introuvable ou non maintenable).");
                }
                case 9 -> agence.afficherStatistiques();
                case 10 -> agence.afficherCatalogueParCategorie();
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        sc.close();
    }

    private static void afficherMenu() {
        System.out.println("\n========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
    }



    private static int lireEntier(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Saisie invalide, entrez un nombre : ");
        }
        int n = sc.nextInt();
        sc.nextLine();
        return n;
    }

    private static double lireDouble(String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("Saisie invalide, entrez un nombre : ");
        }
        double d = sc.nextDouble();
        sc.nextLine();
        return d;
    }

    private static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }



    private static void ajouterVehicule(AgenceLocation agence) {
        System.out.println("Type : 1.Voiture 2.Moto 3.Utilitaire 4.Luxe");
        int type = lireEntier("Type : ");
        if (type < 1 || type > 4) {
            System.out.println("Type invalide.");
            return;
        }
        String immat = lireTexte("Immatriculation : ");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDouble("Tarif journalier : ");

        Vehicule v;
        if (type == 2) {
            v = new Moto(immat, marque, modele, tarif, lireEntier("Cylindrée (cm3) : "));
        } else if (type == 3) {
            double volume = lireDouble("Volume (m3) : ");
            double capacite = lireDouble("Capacité de charge (kg) : ");
            v = new Utilitaire(immat, marque, modele, tarif, volume, capacite);
        } else {
            int places = lireEntier("Nombre de places : ");
            String carburant = lireTexte("Carburant : ");
            boolean auto = lireEntier("Boîte automatique (1=oui, 0=non) : ") == 1;
            if (type == 1) {
                v = new Voiture(immat, marque, modele, tarif, places, carburant, auto);
            } else {
                boolean chauffeur = lireEntier("Chauffeur inclus (1=oui, 0=non) : ") == 1;
                v = new VehiculeLuxe(immat, marque, modele, tarif, places, carburant, auto, chauffeur, new String[]{"WiFi"});
            }
        }
        System.out.println(agence.ajouterVehicule(v) ? "Véhicule ajouté." : "Ajout refusé (doublon ou flotte pleine).");
    }

    private static void ajouterClient(AgenceLocation agence) {
        System.out.println("Type : 1.Particulier 2.Entreprise");
        int type = lireEntier("Type : ");
        if (type != 1 && type != 2) {
            System.out.println("Type invalide.");
            return;
        }
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String permis = lireTexte("Numéro de permis : ");
        String tel = lireTexte("Téléphone : ");
        int naissance = lireEntier("Année de naissance : ");

        Client c;
        if (type == 1) {
            boolean assure = lireEntier("Assuré depuis plus d'un an (1=oui, 0=non) : ") == 1;
            c = new Particulier(nom, prenom, permis, tel, naissance, assure);
        } else {
            String societe = lireTexte("Raison sociale : ");
            String siret = lireTexte("SIRET : ");
            c = new Entreprise(nom, prenom, permis, tel, naissance, societe, siret);
        }
        System.out.println(agence.ajouterClient(c) ? "Client ajouté." : "Ajout refusé (doublon ou tableau plein).");
    }

    private static void louer(AgenceLocation agence) {
        Client c = agence.rechercherClientParPermis(lireTexte("Numéro de permis du client : "));
        if (c == null) {
            System.out.println("Client introuvable.");
            return;
        }
        Vehicule v = agence.rechercherParImmatriculation(lireTexte("Immatriculation du véhicule : "));
        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return;
        }
        int debut = lireEntier("Jour de début (1-365) : ");
        int duree = lireEntier("Durée en jours : ");
        if (debut < 1 || debut > 365 || duree < 1) {
            System.out.println("Dates invalides.");
            return;
        }
        if (agence.louerVehicule(c, v, debut, duree) != null) {
            System.out.println("Contrat créé. Véhicule : " + v.getEtat());
        }
    }



    private static void remplirDemo(AgenceLocation agence) {
        agence.ajouterClient(new Particulier("Dupont", "Lucas", "PERM-1001", "0601020304", 1998, true));
        agence.ajouterClient(new Entreprise("Martin", "Camille", "PERM-2002", "0699887766", 1985, "TransExpress", "12345678900012"));

        agence.ajouterVehicule(new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false));
        agence.ajouterVehicule(new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689));
        agence.ajouterVehicule(new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200));
        agence.ajouterVehicule(new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"}));

        Voiture aEntretenir = new Voiture("AA-555-BB", "Renault", "Clio", 35.0, 5, "Diesel", false);
        aEntretenir.rouler(12000);
        agence.ajouterVehicule(aEntretenir);

        System.out.println("--- Véhicules de démonstration ---");
        agence.afficherFlotte();
        System.out.println("--- Clients de démonstration ---");
        agence.rechercherClientParPermis("PERM-1001").afficherInfos();
        agence.rechercherClientParPermis("PERM-2002").afficherInfos();
    }
}
