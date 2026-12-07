/**
 * Moto de l'agence. Tarif : tarif x nbJours, sans remise.
 * Implémente {@link Maintenable}.
 */

package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {

    private int cylindree;

    /**Constructeur d'initialisation.*/
    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
    }

    /**
     * Indique si le permis A2 ou A est requis.
     * @return true si la cylindrée est strictement supérieure à 125 cm3
     */
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    @Override
    public String getCategorie() {
        return "Moto";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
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
