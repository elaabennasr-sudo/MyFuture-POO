public class agenceMarketing{
    private String nomAgence;
    private campagnePub[] catalogue;
    private int nbCampagnes;
    public agenceMarketing(String nomAgence,  int capaciteMax){
        this.nomAgence=nomAgence;
        this.catalogue=newcampagnePub[capaciteMax];
        this.nbCampagnes=0;
    }
    public boolean ajouterCampage(CampagnePub c){
        if(catalogue.length<capaciteMax){
            catalogue[catalogue.length]=CampagnePub;
            return True;

        }else{
            return False;
        }
    }
    public CampagnePub rechercherPremiereInactive(){
        for(int i=0;i<catalogue.length;i++){
            while(estActive==False){
                return False;

            }
        }
    }
    public int compterCampagnesJusquauPlafond(double plafondTotal){

    }
    public void afficherLesCampagnes(){
        for (int i=0;i<catalogue.length;i++){
            catalogue[i].afficher();
        }
    }

}