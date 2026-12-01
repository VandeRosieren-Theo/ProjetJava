package vehicules;

public class Utilitaire extends Vehicule {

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
}
