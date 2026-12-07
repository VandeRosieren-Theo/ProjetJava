package location;

import clients.Client;
import com.sun.tools.javac.Main;
import interfaces.Maintenable;
import vehicules.*;


/**
 * Classe de gestion centrale de l'agence : elle gère les collections de véhicules,
 * de clients et de contrats (tableaux à capacité fixe) et expose les opérations métier.
 */
public class AgenceLocation {



    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules, nbClients, nbContrats;

    /**Crée une agence vide.*/
    public AgenceLocation(int capV, int capC, int capCo){
        flotte = new Vehicule[capV];
        clients = new Client[capC];
        contrats = new ContratLocation[capCo];
    }

    /**Ajoute un véhicule à la flotte.*/

    public boolean ajouterVehicule(Vehicule v) {
        if (v == null || nbVehicules == flotte.length) return false;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].equals(v)) return false;
        }
        flotte[nbVehicules++] = v;
        return true;
    }

    /**Ajoute un client.*/
    public boolean ajouterClient(Client c) {
        if (c == null || nbClients == clients.length) return false;
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].equals(c)) return false;
        }
        clients[nbClients++] = c;
        return true;
    }

/**Recherche un véhicule par son immatriculation.*/
    public Vehicule rechercherParImmatriculation(String immat) {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getImmatriculation().equalsIgnoreCase(immat)) return flotte[i];
        }
        return null;
    }

/**Recherche un client par son numéro de permis.*/
    public Client rechercherClientParPermis(String numeroPermis) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumeroPermis().equalsIgnoreCase(numeroPermis)) return clients[i];
        }
        return null;
    }

/**Crée et enregistre un contrat de location. Refuse la location si le véhiculen'est pas disponible.*/
    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree) {
        if (c == null || v == null) return null;
        if (!v.estDisponiblePourReservation()) {
            System.out.println("refusé: véhicule pas disponible");
            return  null;
        }
        if (nbContrats == contrats.length) {
            System.out.println("refusé: tableau de contrat plein");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats++] = contrat;
        return contrat;
    }

/**Retourne un véhicule : clôture son contrat en cours.*/
    public boolean retournerVehicule(String immat) {
        for (int i = 0; i < nbContrats; i++) {
            ContratLocation ct = contrats[i];
            if (!ct.isCloture() && ct.getVehicule().getImmatriculation().equalsIgnoreCase(immat)) {
                ct.cloturerContrat();
                return true;
            }
        }
        return false;
    }

    /** Affiche le chiffre d'affaires, le taux d'occupation et le nombre de véhicules à réviser. */
    public void afficherStatistiques() {
        double ca = 0.0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].isCloture()) ca += contrats[i].calculerMontantTotal();
        }
        int loues = 0, aReviser = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) loues++;
            if (flotte[i] instanceof Maintenable && ((Maintenable) flotte[i]).necessiteEntretien()) aReviser++;
        }
        double taux = nbVehicules == 0 ? 0 : 100.0 * loues / nbVehicules;
        System.out.printf("CA : %.2f %s%n", ca, Vehicule.DEVISE);
        System.out.printf("Taux d'occupation : %.1f %%%n", taux);
        System.out.println("Véhicules à réviser : " + aReviser);
    }

    /** Affiche tous les véhicules de la flotte . */
    public void afficherFlotte() {
        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
        }
    }
    /** Affiche les véhicules à l'état DISPONIBLE. */
    public void afficherVehiculesDisponibles() {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].isDisponible()) System.out.println(flotte[i]);
        }
    }
    /** Affiche les véhicules maintenables dont l'entretien est nécessaire. */
    public void afficherVehiculesAEntretenir() {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof Maintenable && ((Maintenable) flotte[i]).necessiteEntretien()) System.out.println(flotte[i]);
        }
    }
    /** Compte et affiche le nombre de véhicules par catégorie . */
    public void compterVehiculesParCategorie() {
        int voitures = 0, motos = 0, utilitaire = 0, luxe = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof VehiculeLuxe) {
                luxe++;
            } else if (flotte[i] instanceof Voiture) {
                voitures++;
            } else if (flotte[i] instanceof Moto) {
                motos++;
            } else if (flotte[i] instanceof Utilitaire) {
                utilitaire++;
            }
        }
        System.out.println("Voitures: " + voitures);
        System.out.println("Vehicules de luxe: " + luxe);
        System.out.println("Motos: " + motos);
        System.out.println("Utilitaires: " + utilitaire);
    }

    /** Affiche les véhicules regroupés par catégorie. */
    public void afficherCatalogueParCategorie() {
        for (int i = 0; i < nbVehicules; i++) {
            String cat = flotte[i].getCategorie();
            boolean traitee = false;
            for (int j = 0; j < i; j++) {
                if (flotte[j].getCategorie().equals(cat)) {
                    traitee = true;
                    break;
                }
            }
            if (traitee) continue;
            System.out.println("=== " + cat + " ===");
            for (int k = 0; k < nbVehicules; k++) {
                if (flotte[k].getCategorie().equals(cat)) System.out.println(flotte[k]);
            }
        }
    }

/**Affiche l'historique des contrats d'un client.*/
    public void afficherHistoriqueClient(String numeroPermis) {
        boolean trouve = false;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                System.out.println(contrats[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun contrat pour ce numéro de permis.");
        }
    }

/**Effectue l'entretien d'un véhicule s'il est maintenable.*/
    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);
        if (v instanceof Maintenable) {
            ((Maintenable) v).effectuerEntretien();
            return true;
        }
        return false;
    }
}
