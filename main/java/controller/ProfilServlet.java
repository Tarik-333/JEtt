package controller;

import dao.MembreDAO;
import model.Membre;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/profil")
public class profilServlet extends HttpServlet {

    private MembreDAO MembreDAO;

    public void init() {
        MembreDAO = new MembreDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("Membre") == null) {
            response.sendRedirect("login");
            return;
        }

        request.getRequestDispatcher("/profil.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("Membre") == null) {
            response.sendRedirect("login");
            return;
        }

        Membre sessionMembre = (Membre) session.getAttribute("Membre");
        String Membrename = request.getParameter("Membrename");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Basic update
        if (MembreDAO.updateMembreprofil(sessionMembre.getId(), Membrename, email, password)) {
            // Update session
            sessionMembre.setMembrename(Membrename);
            sessionMembre.setEmail(email);
            sessionMembre.setPassword(password);
            session.setAttribute("Membre", sessionMembre);
            request.setAttribute("message", "Profil mis à jour avec succès.");
        } else {
            request.setAttribute("error", "Erreur lors de la mise à jour du profil.");
        }

        request.getRequestDispatcher("/profil.jsp").forward(request, response);
    }
}
