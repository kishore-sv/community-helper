<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Request - CommunityHelp</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
    <%@ include file="navbar.jsp" %>
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-12 col-md-8 col-lg-6">
                <div class="card p-4">
                    <h3 class="mb-4">Post a Help Request</h3>
                    <form action="../createRequest" method="post">
                        <div class="mb-3">
                            <label class="form-label">Title</label>
                            <input type="text" name="title" class="form-control" placeholder="What do you need help with?" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Description</label>
                            <textarea name="description" class="form-control" rows="4" placeholder="Provide details about the emergency..." required></textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Location</label>
                            <input type="text" name="location" class="form-control" placeholder="City or Area name" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Emergency Level</label>
                            <select name="type" class="form-select">
                                <option value="normal">Normal - Not urgent</option>
                                <option value="urgent">Urgent - Requires prompt action</option>
                            </select>
                        </div>
                        <div class="mt-4">
                            <button type="submit" class="btn btn-primary w-100 mb-2">Submit Request</button>
                            <a href="../dashboard" class="btn btn-outline-secondary w-100">Cancel</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
