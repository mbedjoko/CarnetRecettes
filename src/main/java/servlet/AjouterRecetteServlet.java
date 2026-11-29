package servlet;

import dao.RecetteRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/ajouter")
public class AjouterRecetteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("jsp/ajouter.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String nom = request.getParameter("nom");
        if (nom == null || nom.isBlank()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Le nom de la recette est obligatoire");
            return;
        }
        RecetteRepository.ajouter(
            nom.trim(),
            request.getParameter("ingredients"),
            request.getParameter("etapes")
        );

        response.sendRedirect("liste");
    }
}

