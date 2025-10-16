package gl;

public class Cadre extends Employe{
    private String departement;
    private double indemnitVoiture;
    
    public Cadre(String nom , String prenom , String dateNaissance , String position , float salaire , String departement , double indemnitVoiture) {
        super(nom , prenom , dateNaissance , position , salaire);
        this.departement = departement;
        this.indemnitVoiture = indemnitVoiture;
    }
    
    public String getDepartement() {
        return this.departement;
    }
    
    public double getIndemnitVoiture() {
        return this.indemnitVoiture;
    }
    
    public void setDepartement(String departement) {
        this.departement =departement;
    }
    
    public void setIndemnitVoiture(double indemnitVoiture) {
        this.indemnitVoiture = indemnitVoiture;
    }
    
    public void  afficherDepartement() {
        System.out.println("le departement " + this.departement + " indemnitVoiture " + this.indemnitVoiture );
    }
}
