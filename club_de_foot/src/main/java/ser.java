import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import oui.Joueur;
import oui.JoueurDAO;
import util.DatabaseConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/ser")
public class ser extends HttpServlet {
    private JoueurDAO joueurDAO;
    private Connection connection;

    @Override
    public void init() throws ServletException {
        try {
            connection = DatabaseConnection.getConnection();
            joueurDAO = new JoueurDAO(connection);
        } catch (SQLException e) {
            throw new ServletException("Erreur lors de la connexion à la base de données", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String email = request.getParameter("email");
        String cin = request.getParameter("cin");
        String password = request.getParameter("password");

        Joueur joueur = new Joueur(nom, prenom, email, cin, password);

        try {
            HttpSession session = request.getSession();
            String sessionEmail = (String) session.getAttribute("email");
            String sessionCin = (String) session.getAttribute("cin");

            if (email.equals(sessionEmail) || cin.equals(sessionCin)) {
                session.setAttribute("errorMessage", "Erreur : L'email ou le CIN existe déjà !");
                response.sendRedirect("NewFile.jsp");
                return;
            }

            if (joueurDAO.verifierInscription(email, cin)) {
                session.setAttribute("errorMessage", "Erreur : L'email ou le CIN existe déjà !");
                response.sendRedirect("NewFile.jsp");
                return;
            }

            joueurDAO.inscription(joueur);

            session.setAttribute("nom", joueur.getNom());
            session.setAttribute("prenom", joueur.getPrenom());
            session.setAttribute("email", joueur.getEmail());
            session.setAttribute("cin", joueur.getCin());
            session.setAttribute("password", joueur.getPassword());

            response.sendRedirect("Stades.jsp");
        } catch (Exception e) {
            response.getWriter().println("Erreur lors de l'ajout du joueur : " + e.getMessage());
        }
    }
}
