/*
    **jiangly
    **compatative programming
 */
package gl;

public class GestionEmployes {

    public static void main(String[] args) {
        Employe employe1 = new Employe("HUBERT" , "Christophe" , "12/03/1988" , "Developpeur" ,4800.0f);
        Employe employe2 = new Employe("RENARD" , "Nathalie" , "02/01/1975" , "Manager" ,7000.0f);
        System.out.println("debit");
        employe1.augmenterSalaire(1200);
        employe1.description();
        employe1.description("HUBERT", "Christophe"); 
        employe1.getDateNaissance();
        employe1.getIdEmploye();
        employe1.getNom();
        employe1.getSalaire();
        employe1.setNom("aissa");
        String nom = employe1.getNom();
        System.out.println(nom);
    }
 
}
