package david;


import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Gaelm
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code app lication logic here
        try{
            int argent = Integer.parseInt(JOptionPane.showInputDialog("David,veuillez entrer le montant ans votre caisse."));
            User dd = new User(argent);
            JOptionPane.showMessageDialog(null,"Aujourd'hui vous avez ajouté:"+dd.getMontant());
            dd.Enregistrer();
        }catch(Exception e){
            System.out.println("Error"+e);
        }
    }
    
}
