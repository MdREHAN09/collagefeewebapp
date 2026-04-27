<%@ page import="java.util.*,com.model.FeePayment"%>

<!DOCTYPE html>
<html>
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

<h2>Report Result</h2>

<table class="table table-bordered">

<tr>
<th>ID</th><th>Name</th><th>Date</th><th>Amount</th><th>Status</th>
</tr>

<%
List<FeePayment> list=(List<FeePayment>)request.getAttribute("data");

for(FeePayment f:list){
%>

<tr>
<td><%=f.getPaymentID()%></td>
<td><%=f.getStudentName()%></td>
<td><%=f.getPaymentDate()%></td>
<td><%=f.getAmount()%></td>
<td><%=f.getStatus()%></td>
</tr>

<% } %>

</table>

<a href="index.jsp" class="btn btn-secondary">Back</a>

</div>

</body>
</html>