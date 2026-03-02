package controller;

import dao.MembreDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/validate")
public class ValidateEmailServlet extends HttpServlet {

    private MembreDAO MembreDAO;

    public void init() {
        MembreDAO = new MembreDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String token = request.getParameter("token");

        if (token != null && !token.isEmpty()) {
            int MembreId = MembreDAO.getMembreIdByToken(token);

            if (MembreId != -1) {
                // Verify Membre
                if (MembreDAO.verifyMembre(MembreId)) {
                    // Delete token
                    MembreDAO.deleteValidationToken(token);
                    request.setAttribute("message", "Votre compte a été validé avec succès ! Vous pouvez maintenant vous connecter.");
                } else {
                    request.setAttribute("error", "Erreur lors de la validation du compte.");
                }
            } else {
                request.setAttribute("error", "Lien de validation invalide ou expiré.");
            }
        } else {
            request.setAttribute("error", "Aucun token fourni.");
        }

        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
}
