package clients;


/**Client professionnel. Bénéficie d'une remise de 10 %.*/
public class Entreprise extends Client{

    private String RaisonSociale;
    private String Siret;

/**Constructeur d'initialisation.*/
    public Entreprise (){
        super();
        RaisonSociale="N/A";
        Siret="N/A";

    }

    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.RaisonSociale = raisonSociale;
        this.Siret = siret;
    }

    public String getRaisonSociale(){
        return RaisonSociale;
    }

    public void setRaisonSociale(String RaisonSociale){
        this.RaisonSociale=RaisonSociale;
    }

    public String getSiret(){
        return Siret;
    }

    public void setSiret(String Siret){
        this.Siret = Siret;
    }




    public double calculerRemise(){
        return 0.10;
    }
}
