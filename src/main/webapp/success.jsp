<!DOCTYPE html>
<html>
<head>
<title>Success</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

<div class="card p-4 shadow">

<h3 class="text-success">Payment Added Successfully!</h3>

<table class="table mt-3">
<tr><th>Student ID</th><td><%=request.getAttribute("studentID")%></td></tr>
<tr><th>Name</th><td><%=request.getAttribute("studentName")%></td></tr>
<tr><th>Date</th><td><%=request.getAttribute("paymentDate")%></td></tr>
<tr><th>Amount</th><td><%=request.getAttribute("amount")%></td></tr>
<tr><th>Status</th><td><%=request.getAttribute("status")%></td></tr>
</table>

<a href="index.jsp" class="btn btn-primary">Back to Home</a>
<a href="DisplayFeePaymentsServlet" class="btn btn-success">View All</a>

</div>

</div>

</body>
</html>