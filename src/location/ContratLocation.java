package location;

import clients.Client;
import vehicules.Vehicule;

public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;



    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours){

    }


    public double calculerMontantTotal(){
        return 0;
    }


    public void cloturerContrat(){

    }

    public double remiseClient() {
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

}
