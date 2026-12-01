package location;

import clients.Client;
import vehicules.Vehicule;


public class AgenceLocation {

    private Client client;
    private Vehicule vehicule;
    private int dureeJours;

    public double remiseClient() {
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }
}
