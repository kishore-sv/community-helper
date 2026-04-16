package controller;

import dao.RequestDAO;
import model.HelpRequest;
import model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/createRequest")
public class CreateRequestServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;
        if (user == null) { response.sendRedirect("jsp/login.jsp"); return; }

        String title = request.getParameter("title");
        String desc = request.getParameter("description");
        String loc = request.getParameter("location");
        String type = request.getParameter("type");

        HelpRequest hr = new HelpRequest();
        hr.setUserId(user.getId());
        hr.setTitle(title);
        hr.setDescription(desc);
        hr.setLocation(loc);
        hr.setEmergencyType(type);

        RequestDAO dao = new RequestDAO();
        if (dao.createRequest(hr)) {
            response.sendRedirect("dashboard");
        } else {
            request.setAttribute("error", "Could not create request.");
            request.getRequestDispatcher("jsp/create-request.jsp").forward(request, response);
        }
    }
}
