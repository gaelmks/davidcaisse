package david;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Gaelm
 */
public class User {
    private int montant;

    public User( int montant) {
        this.montant = montant;
    }
    public int getMontant() {
        return montant;
    }

    public void setMontant(int montant) {
        this.montant = montant;
    }

    public void Enregistrer(){
        BDConnexion bd = new BDConnexion();
        bd.connect();
        String requete="INSERT INTO caisse(montant)" + "value('"+montant+"')";
        bd.Maj(requete);
    }
}
