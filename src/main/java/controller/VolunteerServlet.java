package controller;

import dao.VolunteerDAO;
import model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/volunteer")
public class VolunteerServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;
        if (user == null) { response.sendRedirect("jsp/login.jsp"); return; }

        int requestId = Integer.parseInt(request.getParameter("requestId"));
        VolunteerDAO dao = new VolunteerDAO();
        dao.addVolunteer(requestId, user.getId());
        response.sendRedirect("dashboard");
    }
}
