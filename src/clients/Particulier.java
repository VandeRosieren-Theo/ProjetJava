package clients;

/** Client particulier. Bénéficie d'une remise de 5 %.*/
public class Particulier extends Client {

   private boolean EstAssurePlusUnAn;




    /**Constructeur d'initialisation.*/
    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.EstAssurePlusUnAn = estAssurePlusUnAn;
    }




    public boolean getEstAssurePlusUnAn(){
        return EstAssurePlusUnAn;
    }

    public void setEstAssurePlusUnAn(boolean EstAssurePlusUnAn){
       this.EstAssurePlusUnAn = EstAssurePlusUnAn;
    }



    @Override
    public double calculerRemise(){
        return 0.05;
    }
}
