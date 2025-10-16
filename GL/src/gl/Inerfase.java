package gl;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
public class Inerfase extends JFrame {
    
    public Inerfase() {
            JLabel title = new JLabel("Ajout d'un Employe");
            title.setForeground(Color.BLACK); 
            title.setFont(new Font("Arial", Font.BOLD, 20));
            
            

            JLabel TypeEmploye = new JLabel("Type d'employe"); 
            TypeEmploye.setFont(new Font("Arial", Font.BOLD, 12));


            JLabel JLabelNom = new JLabel("Nom:");
            JLabelNom.setFont(new Font("Arial", Font.BOLD, 12));
            
            JTextField  TextNom = new JTextField();
                    


            JLabel JLabelPrenom = new JLabel("Prenom:");
            JLabelPrenom.setFont(new Font("Arial", Font.BOLD, 12));

            
            JTextField  TextPrenom = new JTextField();

            JLabel JLabelDateNiassance = new JLabel("Date Niassance:");
            JLabelDateNiassance.setFont(new Font("Arial", Font.BOLD, 12));
            
            JTextField  TextDate = new JTextField("");


            JLabel JLabelPosition = new JLabel("Position:");
            JLabelPosition.setFont(new Font("Arial", Font.BOLD, 12));
            
            JTextField  TextPosition = new JTextField("LEBLANC");


            JLabel JLabelSalaire = new JLabel("Salaire:");
            JLabelSalaire.setFont(new Font("Arial", Font.BOLD, 12));
            
            JTextField  TextSaliare = new JTextField("LEBLANC");


            JLabel JLabelDépartement = new JLabel("Département:");
            JLabelDépartement.setFont(new Font("Arial", Font.BOLD, 12));
            
            JTextField  TextDepartement = new JTextField();

            JLabel JLabelIndemnitéVoiture = new JLabel("Indemnité Voiture:");
            JLabelIndemnitéVoiture.setFont(new Font("Arial", Font.BOLD, 12));
            
            JTextField  TextI = new JTextField();

            JLabel JLabelDuréeDeContrat = new JLabel("Durée De Contrat:");
            JLabelDuréeDeContrat.setForeground(Color.GRAY); 
            JLabelDuréeDeContrat.setFont(new Font("Arial", Font.BOLD, 12));

            JLabel JLabelTauxHoraire = new JLabel("Taux Horaire:");
            JLabelTauxHoraire.setForeground(Color.GRAY); 
            JLabelTauxHoraire.setFont(new Font("Arial", Font.BOLD, 12));
            
            setVisible(true);
    }
  
}
