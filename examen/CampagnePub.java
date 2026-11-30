public class CampagnePub{
    private String id;
    private String nomClient;
    private double budgetBase;
    private String typeMedia;
    private boolean estActive;
    public CampagnePub1(String id,String nomClient, double budgetBase, String typeMedia){
        this.id=id;
        this.nomClient=nomClient;
        this.budgetBase=budgetBase;
        this.typeMedia=typeMedia;
        this.estActive=True;
    }
    public CampagnePub2(String id, String nomClient){
        this.budgetBase=200;
        this.typeMedia="social";

    }
    public String getId(){
        return id;
    }
    public String getNomClient(){
        return nomClient;
    }
    public double getBudgetBase(){
        return budgetBase;
    }
    public String getTypeMedia(){
        return typeMedia;
    }
    public boolean getEstActive(){
        return estActive;
    }
    public void setId(String id){
        this.id=id;
    }
    public void setNomClient(String nomClient){
        this.nomClient=nomClient;
    }
    public void setBudgetBase(double budgetBase){
        this.budgetBase=budgetBase;
        if (budgetBase<=0){
            budgetBase=100;
        }
    }
    public void setTypeMedia(String typeMedia){
        this.typeMedia=typeMedia;
    }
    public void setEstActive(boolean estActive){
        this.estActive=estActive;
    }
    public double calculerTotal(){
            switch(typeMedia){
                 case "Social":
                    return budgetBase*1.15;
                  case "Search":
                    return budgetBase*1.2;

                  case"Display":
                    return budgetBase*1.1;
                   default:
                    return budgetBase*1.05; 
            }
            }
    public void afficher(){
                System.out.println("les données sont"  +id+"/"+nomClient+"/"+typeMedia);
            }


                   

}
