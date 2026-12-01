package vehicules;

import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {

    private double volumeChargement;
    private double capaciteCharge;

    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);
        volumeChargement = volume;
        capaciteCharge = capacite;
    }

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
