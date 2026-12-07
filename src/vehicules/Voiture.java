/**
 * Voiture de l'agence. Tarif : tarif x nbJours, avec -10 % à partir de 7 jours.
 * Implémente {@link Maintenable}.
 */

package vehicules;

import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable {

    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;

    /** Constructeur d'initialisation.*/
    public Voiture(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        nombrePlaces = places;
        typeCarburant = carburant;
        boiteAutomatique = auto;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + nombrePlaces + " places " + typeCarburant + ", boîte automatique : " + (boiteAutomatique ? "oui" : "non");
    }


    @Override
    public String getCategorie() {
        return "Voiture";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours >= 7)
            return tarifJournalier * nbJours * 0.90;
        return tarifJournalier * nbJours;
    }
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    @Override
    public void planifierEntretien(int km) {
        kmProchainEntretien = km;
    }

    @Override
    public void effectuerEntretien() {
        setEtat(EtatVehicule.EN_MAINTENANCE);
        journaliser("entretien effectué à " + kilometrage + " km");
        kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        setEtat(EtatVehicule.DISPONIBLE);
    }
}
