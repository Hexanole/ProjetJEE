package oui;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JoueurDAO {
    private Connection connection;

    public JoueurDAO(Connection connection) {
        this.connection = connection;
    }

    public void inscription(Joueur joueur) {
        try {
            PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO joueur (nom, prenom, email, cin, password) VALUES (?, ?, ?, ?, ?);"
            );
            statement.setString(1, joueur.getNom());
            statement.setString(2, joueur.getPrenom());
            statement.setString(3, joueur.getEmail());
            statement.setString(4, joueur.getCin());
            statement.setString(5, joueur.getPassword());
            statement.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public boolean verifierConnexion(String email, String password) throws SQLException {
        String sql = "SELECT * FROM joueur WHERE email = ? AND password = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();  
            }
        }
    }
    public boolean verifierInscription(String email, String cin) throws SQLException {
        String sql = "SELECT * FROM joueur WHERE email = ? AND cin = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) { 
            statement.setString(1, email);
            statement.setString(2, cin);

            try (ResultSet resultSet = statement.executeQuery()) { 
                return resultSet.next();
            }
        }
    }
    
    
    

        

   

}
