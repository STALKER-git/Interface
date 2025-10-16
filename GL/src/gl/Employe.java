package gl;

public class Employe {
    
    private static long idEmploye , count = 0;
    private String nom, prenom , dateNaissance , position;
    private double salaire;   
    //************ consturtor par default********************
    public Employe() {
        this.idEmploye = 0;
        this.nom = null;
        this.prenom = null;
        this.dateNaissance = null;
        this.position = null;
        this.salaire = 0.0f;
    };
    //****************constructor*****************************
    public Employe(String nom , String prenom , String dateNaissance , String position , float salaire) {
        this.idEmploye = ++count;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.position = position;
        this.salaire = salaire;
    };
    
    //**************get function *************************
    public long getIdEmploye() {
        return this.idEmploye;
    }
    
    public String getNom() {
        return this.nom;
    }
    
    public String getPrenom() {
        return this.prenom;
    }
    
    public String getDateNaissance() {
        return this.dateNaissance;
    }
    
    public String getPosition() {
        return this.position;
    }
    
    public double getSalaire() {
        return this.salaire;
    }
    
    //*************** set function *****************
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public void setDateNaissance(String DN) {
        this.dateNaissance = DN;
    }
    
    public void setPosition(String position) {
        this.position = position;
    }
    
    public void setSalaire(float salaire){
        this.salaire = salaire;
    }
    
    
    public void description() {
        System.out.println(this.nom +" " + this.prenom + " est un(e) employe,Developpeur,ne(e) le "+
                this.dateNaissance + ",et il/elle a un salaire menuel de: " + this.salaire + "€");
    }
    
    public void description(String prenom , String nom) {
        if(prenom.equals(this.prenom) && nom.equals(this.nom)) {
            System.out.println("L'identifiant d' employe " + nom + " " + prenom + ",est : " + this.idEmploye);
        }
    }
    
    public void augmenterSalaire(float montant) {
        this.salaire += montant;
        System.out.println("augmentation est fait");
    }
    
    public double obtenirSalaireAnnuel() {
        return this.salaire * 12;
    }
    
}
