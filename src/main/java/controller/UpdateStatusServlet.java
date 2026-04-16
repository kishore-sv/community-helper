package controller;

import dao.RequestDAO;
import model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/updateStatus")
public class UpdateStatusServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;
        if (user == null) { response.sendError(403); return; }

        int requestId = Integer.parseInt(request.getParameter("requestId"));
        String status = request.getParameter("status");

        RequestDAO dao = new RequestDAO();
        dao.updateStatus(requestId, user.getId(), status);
        response.sendRedirect("dashboard");
    }
}
