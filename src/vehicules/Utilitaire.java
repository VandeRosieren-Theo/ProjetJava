/**
 * Véhicule utilitaire de l'agence. Tarif : tarif x nbJours + 20 EUR de frais fixes.
 * Implémente {@link Maintenable}.
 */


package vehicules;

import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {

    private double volumeChargement;
    private double capaciteCharge;


    /** Constructeur d'initialisation*/
    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);
        volumeChargement = volume;
        capaciteCharge = capacite;
    }

    /**
     * Indique si l'utilitaire peut transporter une charge donnée.
     *
     * @param poidsKg poids de la charge en kg
     * @return true si le poids est inférieur ou égal à la capacité de charge
     */
    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours +  20;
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
