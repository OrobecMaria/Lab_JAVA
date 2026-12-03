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
import dao.DistrictDbDAO;
import domain.Area;
import domain.District;
import exception.DAOException;

@WebServlet("/district")
public class DistrictServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ConnectionProperty prop;

    public DistrictServlet() throws IOException {
        super();
        prop = new ConnectionProperty();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        List<District> districts;
        List<Area> areas;

        DistrictDbDAO districtDao = new DistrictDbDAO();
        AreaDbDAO areaDao = new AreaDbDAO();

        try {
            districts = districtDao.findAll();
            areas = areaDao.findAll();
            // Заполняем навигационное свойство parentArea для каждого района
            for (District district : districts) {
                district.setParentArea(areaDao.findById(district.getIdArea(), areas));
            }
            request.setAttribute("districts", districts);
            request.setAttribute("areas", areas);
        } catch (DAOException e) {
            e.printStackTrace();
        }

        request.getRequestDispatcher("/views/district.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}