package location;

import clients.Client;
import interfaces.Reservable;
import vehicules.Vehicule;

/**
 * Contrat de location reliant un client, un véhicule et une période.
 * Deux contrats sont égaux s'ils ont le même client, le même véhicule et la même date de début.
 */

public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;


    /**
     * Crée un contrat et réserve le véhicule (état LOUE). La disponibilité doit être
     * vérifiée au préalable par l'agence.
     */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours){
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;


        vehicule.reserver(client , dureeJours);

    }

    /**
     * Calcule le montant total : tarif de location x (1 - remise du client).
     * @return le montant total en euros
     */
    public double calculerMontantTotal(){
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise()) ;
    }

    /** Clôture le contrat et libère le véhicule (état DISPONIBLE). */
    public void cloturerContrat(){

        cloture = true;

        vehicule.libererReservation();
    }

   /* public double remiseClient() {
        return vehicule.calculerTarifLocation(nbJours) * (1 - client.calculerRemise());
    }
    */

    public Client getClient() {return client;}
    public Vehicule getVehicule() {return vehicule;}
    public boolean isCloture() {return cloture;}
}
