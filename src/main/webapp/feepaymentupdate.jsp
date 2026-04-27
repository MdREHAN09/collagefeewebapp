<html>
<body>

<h2>Update Fee</h2>

<form action="UpdateFeePaymentServlet" method="post">

Payment ID: <input type="number" name="paymentID" required><br><br>

Name: <input type="text" name="studentName" required><br><br>

Amount: <input type="number" name="amount" step="0.01" min="0" required><br><br>

Status:
<select name="status">
<option>Paid</option>
<option>Overdue</option>
</select><br><br>

<input type="submit" value="Update">

</form>

</body>
</html>