package oui;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReservationstademoyenDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/club_de_sport";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public boolean isHoraireReserved(String horaire, String jour) throws Exception {
        String query = "SELECT COUNT(*) FROM stademoyen WHERE horaire = ? AND jour = ? AND status = 'Reserved'";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, horaire);
            ps.setString(2, jour);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }

    public void insertReservation(String email, String nom, String prenom, String horaire, String jour, String status) throws Exception {
        String query = "INSERT INTO stademoyen (email, nom, prenom, horaire, status, jour) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, email);
            ps.setString(2, nom);
            ps.setString(3, prenom);
            ps.setString(4, horaire);
            ps.setString(5, status);
            ps.setString(6, jour);
            ps.executeUpdate();
        }
    }

    public String verifyAndReserve(String email, String nom, String prenom, String horaire, String jour, String status) throws Exception {
        if (isHoraireReserved(horaire, jour)) {
            return "Ce créneau est déjà réservé !";
        } else {
            insertReservation(email, nom, prenom, horaire, jour, status);
            return "Réservation validée pour " + jour + " à " + horaire;
        }
    }
}
