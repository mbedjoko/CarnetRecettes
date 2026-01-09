package servlet;

import dao.RecetteRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/detail")
public class DetailRecetteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        request.setAttribute("recette",
                RecetteRepository.getParId(id));
        request.getRequestDispatcher("jsp/detail.jsp")
               .forward(request, response);
    }
}

