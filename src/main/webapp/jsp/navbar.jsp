<%@ page import="model.User" %>
<% User currentUser = (User) session.getAttribute("user"); %>
<nav class="navbar navbar-expand-lg navbar-light fixed-top">
    <div class="container-fluid">
        <a class="navbar-brand" href="<%= request.getContextPath() %>/dashboard">CommunityHelp</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <% if (currentUser == null) { %>
                    <li class="nav-item"><a class="nav-link" href="<%= request.getContextPath() %>/jsp/login.jsp">Login</a></li>
                    <li class="nav-item"><a class="nav-link" href="<%= request.getContextPath() %>/jsp/register.jsp">Signup</a></li>
                <% } else { %>
                    <li class="nav-item"><a class="nav-link" href="<%= request.getContextPath() %>/dashboard">Dashboard</a></li>
                    <li class="nav-item"><a class="nav-link" href="<%= request.getContextPath() %>/jsp/create-request.jsp">Request Help</a></li>
                    <li class="nav-item"><a class="nav-link text-danger" href="<%= request.getContextPath() %>/logout">Logout</a></li>
                <% } %>
            </ul>
        </div>
    </div>
</nav>
<!-- Add spacing for fixed navbar -->
<div style="margin-top: 70px;"></div>
