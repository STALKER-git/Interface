package gl;

public class EmployeTemporaire extends Employe {
    private int dureeContrat;
    private double tauxHoraire;
    public EmployeTemporaire(String nom , String prenom , String dateNaissance , String position , float salaire , int dureeContrat , double tauxHoraire) {
        super(nom , prenom , dateNaissance , position , salaire);
        this.dureeContrat = dureeContrat;
        this.tauxHoraire = tauxHoraire;
    }
    
    public int getDureeContrat() {
        return this.dureeContrat;
    }
    
    public double getTauxHoraire() {
        return this.tauxHoraire;
    }
    
    public void setDureeContrat(int dureeContrat) {
        this.dureeContrat = dureeContrat;
    }
    
    public void seTtauxHoraire(double tauxHoraire){
        this.tauxHoraire = tauxHoraire;
    }
    
    
    public void afficherContrat() {
        System.out.println("le dureeContrat " + this.dureeContrat + " tauxHoraire " + this.tauxHoraire );
    }
    
}
