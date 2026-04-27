<%@ page import="com.model.FeePayment"%>
<html>
<body>

<h2>Deleted Successfully!</h2>

<%
FeePayment f = (FeePayment) request.getAttribute("data");
%>

<table border="1">
<tr><th>ID</th><td><%=f.getPaymentID()%></td></tr>
<tr><th>Name</th><td><%=f.getStudentName()%></td></tr>
<tr><th>Amount</th><td><%=f.getAmount()%></td></tr>
<tr><th>Status</th><td><%=f.getStatus()%></td></tr>
</table>

<br><a href="index.jsp">Back</a>

</body>
</html>