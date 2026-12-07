/**
 * Comportement transversal : un objet assurable peut souscrire une assurance
 * et se voir calculer une prime journalière.
 *
 */


package interfaces;

public interface Assurable {

    /** Taux de base appliqué au tarif journalier pour calculer la prime. */
    double TAUX_BASE_ASSURANCE = 0.03;

    /**
     * Calcule la prime d'assurance journalière.
     *
     * @return la prime journalière en euros (TAUX_BASE_ASSURANCE x tarif journalier)
     */
    double calculerPrimeAssurance();

    /**
     * Indique si une assurance a été souscrite.
     *
     * @return true si l'objet est assuré, false sinon
     */
    boolean estAssure();

    /**
     * Souscrit une assurance et mémorise la franchise.
     *
     * @param montantFranchise montant de la franchise en euros (doit être positif)
     */
    void souscrireAssurance(double montantFranchise);




}
