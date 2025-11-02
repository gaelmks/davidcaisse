package david;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Gaelm
 */
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import javax.swing.*;
public class BDConnexion {
    Connection con=null;
    ResultSet rs;
    Statement st;
    public Connection connect(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/david","root","");
            System.out.println("Connexion etablie");
        }catch(Exception e){
            System.out.println("Erreur de connexion" +e.getMessage());
        }
        return con;
    }
    public void Maj(String requete){
        try{
            connect();
            st=con.createStatement();
            st.executeUpdate(requete);
            JOptionPane.showMessageDialog(null,"Mise a jour reussie");
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"echec de mise a jour");
        }
    }
}
