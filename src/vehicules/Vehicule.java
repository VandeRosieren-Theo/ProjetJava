package vehicules;

import interfaces.Assurable;
import interfaces.Reservable;

import java.util.Objects;
import clients.Client;

public abstract class Vehicule implements Assurable, Reservable {

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;

    private double franchise;
    private boolean assure;

    protected static int compteurVehicules;
    public static final String DEVISE = "EUR";

    public Vehicule() {
        immatriculation = "N/A";
        marque = "N/A";
        etat = EtatVehicule.DISPONIBLE;
        kilometrage = 0;
        tarifJournalier = 0.0;
        franchise = 0.0;
        assure = false;
        compteurVehicules++;
        System.out.println("Constructeur par défaut appelé");
    }

    public Vehicule(String immat, String marque, String modele, double tarif) {
        immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        tarifJournalier = tarif;
        this.franchise=franchise;
        this.assure = false;
        compteurVehicules++;
        System.out.println("Constructeur d'initialisation appelé");
    }

    public Vehicule(Vehicule v) {
        immatriculation = v.immatriculation;
        marque = v.marque;
        modele = v.modele;
        tarifJournalier = v.tarifJournalier;
        kilometrage = v.kilometrage;
        etat = v.etat;
        franchise=v.franchise;
        assure = v.assure;
        compteurVehicules++;
        System.out.println("Constructeur de copie appelé");
    }

    public void rouler(int km) {
        kilometrage += km;
    }

    public void afficherInfos() {
        System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='" + marque + "', modele='" + modele + "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", etat=" + etat + "}");
    }

    public String getImmatriculation() {return immatriculation;}
    public String getMarque() {return marque;}
    public String getModele() {return modele;}
    public int getKilometrage() {return kilometrage;}
    public double getTarifJournalier() {return tarifJournalier;}
    public EtatVehicule getEtat() {return etat;}
    public boolean isDisponible() {return etat == EtatVehicule.DISPONIBLE;}
    public static int getCompteurVehicules() {return compteurVehicules;}

    public void setMarque(String marque) {this.marque = marque;}
    public void setModele(String modele) {this.modele = modele;}
    public void setEtat(EtatVehicule etat) {this.etat = etat;}
    public void setKilometrage(int km) {
        if (km >= 0) kilometrage = km;
        else System.out.println("Err: kilometrage négatif");
    }
    public void setTarifJournalier(double tarif) {
        if (tarif < 0) System.out.println("Err: tarif négatif");
        else tarifJournalier = tarif;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE, etat);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }



    public abstract double calculerTarifLocation(int nbJours);

    public abstract String getCategorie();

    protected void journaliser(String action){
        System.out.println("[LOG] catégorie immatriculation : " + action);
    }
    public double getFranchise() {
        return franchise;
    }

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    @Override
    public boolean estAssure() {
        return assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        if (montantFranchise < 0) {
            System.out.println("Err: montant de franchise négatif");
            return;
        }
        this.franchise = montantFranchise;
        this.assure = true;
    }


    @Override
    public boolean estDisponiblePourReservation() {
        return this.etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours) {
        if (!estDisponiblePourReservation()) {
            System.out.println("Réservation refusée pour " + immatriculation + " : véhicule " + etat);
            return;
        }
        this.etat = EtatVehicule.LOUE;
        String infoClient = (client != null) ? client.getNom() + " " + client.getPrenom() : "client inconnu";
        journaliser("réservé pour " + dureeJours + " jour(s) (" + infoClient + ")");
    }

    @Override
    public void libererReservation() {
        this.etat = EtatVehicule.DISPONIBLE;
        journaliser("réservation libérée -> DISPONIBLE");
    }


}
