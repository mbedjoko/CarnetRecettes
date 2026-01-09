package servlet;

import dao.RecetteRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/rechercher")
public class RechercheRecetteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nom = request.getParameter("nom");

        request.setAttribute("recettes",
                RecetteRepository.rechercher(nom));

        request.getRequestDispatcher("jsp/liste.jsp")
               .forward(request, response);
    }
}

