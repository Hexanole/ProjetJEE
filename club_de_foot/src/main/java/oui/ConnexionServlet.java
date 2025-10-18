package oui;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import util.DatabaseConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/connexion")
public class ConnexionServlet extends HttpServlet {
    private Connection connection;

    @Override
    public void init() throws ServletException {
        try {
            connection = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            throw new ServletException("Erreur lors de la connexion à la base de données", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            if (verifierIdentifiants(email, password)) {
                Joueur joueur = getJoueurByEmail(email);

                if (joueur != null) {
                    HttpSession session = request.getSession();
                    session.setAttribute("id", joueur.getId());
                    session.setAttribute("nom", joueur.getNom());
                    session.setAttribute("prenom", joueur.getPrenom());
                    session.setAttribute("email", joueur.getEmail());
                    session.setAttribute("cin", joueur.getCin());
                    session.setAttribute("password", joueur.getPassword());
                    response.sendRedirect("Stades.jsp");
                } else {
                    request.setAttribute("errorMessage", "Erreur : Impossible de récupérer les données du joueur.");
                    request.getRequestDispatcher("connexion.jsp").forward(request, response);
                }
            } else {
                request.setAttribute("errorMessage", "Erreur : Email ou mot de passe incorrect");
                request.getRequestDispatcher("connexion.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            request.setAttribute("errorMessage", "Erreur de connexion à la base de données : " + e.getMessage());
            request.getRequestDispatcher("connexion.jsp").forward(request, response);
        }
    }

    private boolean verifierIdentifiants(String email, String password) throws SQLException {
        String sql = "SELECT * FROM joueur WHERE email = ? AND password = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    private Joueur getJoueurByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM joueur WHERE email = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Joueur joueur = new Joueur();
                    joueur.setId(resultSet.getInt("id"));
                    joueur.setNom(resultSet.getString("nom"));
                    joueur.setPrenom(resultSet.getString("prenom"));
                    joueur.setEmail(resultSet.getString("email"));
                    joueur.setCin(resultSet.getString("cin"));
                    joueur.setPassword(resultSet.getString("password"));
                    return joueur;
                }
            }
        }
        return null;
    }
}
