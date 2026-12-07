/**
 * Comportement transversal : un objet réservable peut être loué puis libéré.
 */


package interfaces;

import clients.Client;

public interface Reservable {

    /**
     * Indique si l'objet peut être réservé.
     *
     * @return true si l'objet est à l'état DISPONIBLE
     */
    boolean estDisponiblePourReservation();

    /**
     * Réserve l'objet pour un client : l'état passe à LOUE.
     * La réservation est refusée si l'objet n'est pas disponible.
     *
     * @param client le client qui réserve
     * @param dureeJours durée de la réservation en jours
     */
    void reserver(Client client, int dureeJours);

    /** Libère la réservation : l'état repasse à DISPONIBLE. */
    void libererReservation();


}
