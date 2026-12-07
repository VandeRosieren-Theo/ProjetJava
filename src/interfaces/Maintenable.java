/**
 * Comportement transversal : un objet maintenable nécessite un entretien
 * régulier selon son kilométrage.
 */


package interfaces;

public interface Maintenable {

    /** Nombre de kilomètres entre deux entretiens. */
    int KM_ENTRE_ENTRETIENS = 10000;

    /**
     * Fixe le kilométrage du prochain entretien.
     *
     * @param kmProchainEntretien kilométrage auquel l'entretien est prévu
     */
    void planifierEntretien(int kmProchainEntretien);

    /**
     * Indique si le seuil d'entretien est atteint.
     *
     * @return true si le kilométrage est supérieur ou égal au prochain entretien
     */
    boolean necessiteEntretien();

    /**
     * Effectue l'entretien : passage en maintenance, journalisation, calcul du
     * prochain entretien (kilométrage + KM_ENTRE_ENTRETIENS), puis retour à DISPONIBLE.
     */
    void effectuerEntretien();


}
