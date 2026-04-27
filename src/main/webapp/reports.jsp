<!DOCTYPE html>
<html>
<head>
<title>Reports</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

<h2 class="text-center">Reports</h2>

<div class="d-grid gap-3 col-6 mx-auto mt-4">

<a href="ReportServlet?type=overdue" class="btn btn-danger">
Overdue Payments
</a>

<a href="ReportServlet?type=all" class="btn btn-success">
All Payments
</a>

<a href="report_form.jsp" class="btn btn-primary">
Total Collection (Date Range)
</a>

<a href="index.jsp" class="btn btn-secondary">
Back
</a>

</div>

</div>

</body>
</html>