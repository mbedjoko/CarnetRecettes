package servlet;

import dao.RecetteRepository;
import model.Recette;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/detail")
public class DetailRecetteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Identifiant invalide");
            return;
        }

        Recette recette = RecetteRepository.getParId(id);
        if (recette == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Recette introuvable");
            return;
        }
        request.setAttribute("recette", recette);
        request.getRequestDispatcher("jsp/detail.jsp")
               .forward(request, response);
    }
}

