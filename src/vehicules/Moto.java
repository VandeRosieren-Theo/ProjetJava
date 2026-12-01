package vehicules;

public class Moto extends Vehicule {

    private int cylindree;

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
    }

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
}
