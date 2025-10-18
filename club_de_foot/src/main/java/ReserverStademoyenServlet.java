import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import oui.ReservationminifootDAO;
import oui.ReservationstademoyenDAO;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/ReserverStademoyenServlet")
public class ReserverStademoyenServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ReservationstademoyenDAO reservationDAO;

    public ReserverStademoyenServlet() {
        this.reservationDAO = new ReservationstademoyenDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        String nom = (String) session.getAttribute("nom");
        String prenom = (String) session.getAttribute("prenom");
        String email = (String) session.getAttribute("email");

        String horaire = request.getParameter("horaire");
        String jour = request.getParameter("jour");
        String status = "Reserved";

        try {
            String message = reservationDAO.verifyAndReserve(email, nom, prenom, horaire, jour, status);

            Map<String, String> messages = (Map<String, String>) request.getAttribute("messages");
            if (messages == null) {
                messages = new HashMap<>();
            }
            messages.put(horaire, message);
            request.setAttribute("messages", messages);

            request.getRequestDispatcher("stademoyen.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("messageErreur", "Erreur lors de la réservation.");
            request.getRequestDispatcher("stademoyen.jsp").forward(request, response);
        }
    }
}
