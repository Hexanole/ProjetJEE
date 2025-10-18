import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import oui.ReservationDAO;
import oui.ReservationminifootDAO;
import oui.ReservationstademoyenDAO;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/ReserverStadeServlet")
public class ReserverStadeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ReservationDAO reservationDAO;

    public ReserverStadeServlet() {
        this.reservationDAO = new ReservationDAO();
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

            request.getRequestDispatcher("grandStade.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("messageErreur", "Erreur lors de la réservation.");
            request.getRequestDispatcher("grandStade.jsp").forward(request, response);
        }
    }
}
