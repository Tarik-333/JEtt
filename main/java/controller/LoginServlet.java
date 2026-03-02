package controller;

import dao.MembreDAO;
import model.Membre;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private MembreDAO MembreDAO;

    public void init() {
        MembreDAO = new MembreDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Membre Membre = MembreDAO.getMembreByEmailAndPassword(email, password);

        if (Membre != null) {
            if (!Membre.isVerified()) {
                request.setAttribute("error", "Votre compte n'est pas encore validé. Veuillez vérifier vos emails.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("Membre", Membre);
            
            // Set default language if not already set
            if(session.getAttribute("lang") == null) {
                session.setAttribute("lang", "fr");
            }

            response.sendRedirect("Articles");
        } else {
            request.setAttribute("error", "Email ou mot de passe incorrect.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
