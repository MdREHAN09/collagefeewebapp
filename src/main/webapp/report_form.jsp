<!DOCTYPE html>
<html>
<head>
<title>Date Report</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

<h2>Total Collection</h2>

<form action="ReportServlet" method="post">

<input class="form-control mb-2" type="date" name="fromDate" required>
<input class="form-control mb-2" type="date" name="toDate" required>

<button class="btn btn-primary">Generate</button>

</form>

</div>

</body>
</html>