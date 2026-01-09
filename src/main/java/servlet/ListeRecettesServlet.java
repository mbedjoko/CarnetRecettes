package servlet;

import dao.RecetteRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/liste")
public class ListeRecettesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("recettes", RecetteRepository.getToutes());
        request.getRequestDispatcher("jsp/liste.jsp")
               .forward(request, response);
    }
}
