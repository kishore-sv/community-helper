<%@ page import="java.util.List, model.*" %>
<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - CommunityHelp</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="navbar.jsp" %>
    <div class="container">
        <div class="row mb-4">
            <div class="col-12">
                <div class="card p-3 mb-0">
                    <form class="row g-2" action="dashboard" method="get">
                        <div class="col-12 col-md-4">
                            <input type="text" name="location" class="form-control" placeholder="Search by location...">
                        </div>
                        <div class="col-6 col-md-3">
                            <select name="type" class="form-select">
                                <option value="">All Types</option>
                                <option value="urgent">Urgent</option>
                                <option value="normal">Normal</option>
                            </select>
                        </div>
                        <div class="col-6 col-md-2">
                            <button type="submit" class="btn btn-secondary w-100">Filter</button>
                        </div>
                        <div class="col-12 col-md-3">
                            <a href="jsp/create-request.jsp" class="btn btn-primary w-100">Post Request</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <div class="row">
            <% 
                List<HelpRequest> list = (List<HelpRequest>) request.getAttribute("requests");
                if (list != null && !list.isEmpty()) {
                    for (HelpRequest r : list) {
            %>
            <div class="col-12 col-md-6 col-lg-4">
                <div class="card h-100">
                    <div class="card-header d-flex justify-content-between align-items-center">
                        <span class="text-truncate" style="max-width: 70%;"><%= r.getTitle() %></span>
                        <span class="badge badge-<%= r.getEmergencyType() %> text-uppercase"><%= r.getEmergencyType() %></span>
                    </div>
                    <div class="card-body d-flex flex-column">
                        <p class="text-muted small mb-2"><%= r.getUserName() %> • <%= r.getLocation() %></p>
                        <p class="card-text flex-grow-1"><%= r.getDescription() %></p>
                        <div class="mt-auto border-top pt-3">
                            <div class="d-flex justify-content-between align-items-center mb-3">
                                <span>Status: <strong class="text-primary"><%= r.getStatus() %></strong></span>
                                <span class="badge bg-light text-dark border"><%= r.getVolunteerCount() %> Volunteers</span>
                            </div>
                            
                            <% if (currentUser.getId() != r.getUserId()) { %>
                                <form action="volunteer" method="post" class="m-0">
                                    <input type="hidden" name="requestId" value="<%= r.getId() %>">
                                    <button class="btn btn-outline-primary w-100">Offer Help</button>
                                </form>
                            <% } else { %>
                                <form action="updateStatus" method="post" class="m-0">
                                    <input type="hidden" name="requestId" value="<%= r.getId() %>">
                                    <div class="input-group input-group-sm">
                                        <select name="status" class="form-select">
                                            <option value="Pending" <%= r.getStatus().equals("Pending") ? "selected" : "" %>>Pending</option>
                                            <option value="In Progress" <%= r.getStatus().equals("In Progress") ? "selected" : "" %>>In Progress</option>
                                            <option value="Resolved" <%= r.getStatus().equals("Resolved") ? "selected" : "" %>>Resolved</option>
                                        </select>
                                        <button class="btn btn-dark">Update</button>
                                    </div>
                                </form>
                            <% } %>
                        </div>
                    </div>
                </div>
            </div>
            <% 
                    }
                } else {
            %>
                <div class="col-12 text-center py-5">
                    <p class="text-muted">No help requests found.</p>
                </div>
            <% } %>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
