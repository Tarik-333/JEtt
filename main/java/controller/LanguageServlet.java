package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/language")
public class LanguageServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String lang = request.getParameter("lang");
        
        if (lang != null && (lang.equals("fr") || lang.equals("en"))) {
            HttpSession session = request.getSession();
            session.setAttribute("lang", lang);
        }

        // Redirect back to the referring page
        String referer = request.getHeader("Referer");
        if (referer != null) {
            response.sendRedirect(referer);
        } else {
            response.sendRedirect("Articles");
        }
    }
}
