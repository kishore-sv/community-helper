package controller;

import dao.RequestDAO;
import dao.VolunteerDAO;
import model.HelpRequest;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("jsp/login.jsp");
            return;
        }

        String location = request.getParameter("location");
        String type = request.getParameter("type");

        RequestDAO dao = new RequestDAO();
        List<HelpRequest> requests = dao.getAllRequests(location, type);
        
        request.setAttribute("requests", requests);
        request.getRequestDispatcher("jsp/dashboard.jsp").forward(request, response);
    }
}
