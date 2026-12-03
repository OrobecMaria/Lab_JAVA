package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import dao.AreaDbDAO;
import dao.ConnectionProperty;
import domain.Area;
import exception.DAOException;

@WebServlet("/area")
public class AreaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ConnectionProperty prop;

    public AreaServlet() throws IOException {
        super();
        prop = new ConnectionProperty();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        List<Area> areas;
        AreaDbDAO dao = new AreaDbDAO();

        try {
            areas = dao.findAll();
            request.setAttribute("areas", areas);
        } catch (DAOException e) {
            e.printStackTrace();
        }

        request.getRequestDispatcher("/views/area.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}