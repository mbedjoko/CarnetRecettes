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

        RecetteRepository.ajouter(
            request.getParameter("nom"),
            request.getParameter("ingredients"),
            request.getParameter("etapes")
        );

        response.sendRedirect("liste");
    }
}

