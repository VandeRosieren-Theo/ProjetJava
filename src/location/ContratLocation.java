package location;

import clients.Client;
import interfaces.Reservable;
import vehicules.Vehicule;

public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;



    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours){
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;


        vehicule.reserver(client , dureeJours);

    }


    public double calculerMontantTotal(){
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise()) ;
    }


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
