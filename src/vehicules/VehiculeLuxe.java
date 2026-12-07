/**
 * Voiture haut de gamme, éventuellement avec chauffeur. Hérite de {@link Voiture}.
 * Tarif : tarif Voiture (remise de 10 % incluse dès 7 jours) x 1,5, puis + 80 EUR
 * par jour si le chauffeur est inclus.
 */

package vehicules;

public class VehiculeLuxe extends Voiture {

    private boolean chauffeurInclus;
    private String[] options;

    /**Constructeur d'initialisation.*/
    public VehiculeLuxe(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto, boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        chauffeurInclus = chauffeur;
        this.options = options;
    }


    @Override
    public String getCategorie() {
        return "Luxe";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double tarifVoiture = tarifJournalier * nbJours * 1.5;

        if (nbJours >= 7) {
            tarifVoiture *= 0.90;
        }
        if (chauffeurInclus){
            tarifVoiture += 80 * nbJours;
        }

        return tarifVoiture;
    }
}
