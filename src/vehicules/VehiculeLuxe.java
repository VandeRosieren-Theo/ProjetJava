package vehicules;

public class VehiculeLuxe extends Voiture {

    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto, boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        chauffeurInclus = chauffeur;
        this.options = options;
    }
}
