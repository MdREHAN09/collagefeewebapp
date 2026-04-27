<!DOCTYPE html>
<html>
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

<script>
function validateForm(){
let amt=document.forms["f"]["amount"].value;
if(amt<0){
alert("Amount cannot be negative!");
return false;
}
}
</script>
</head>

<body class="bg-light">

<div class="container mt-5">
<h2>Add Fee</h2>

<form name="f" action="AddFeePaymentServlet" method="post" onsubmit="return validateForm()">

<input class="form-control mb-2" type="number" name="studentID" placeholder="Student ID" required>

<input class="form-control mb-2" type="text" name="studentName" placeholder="Student Name" required>

<input class="form-control mb-2" type="date" name="paymentDate" required>

<input class="form-control mb-2" type="number" step="0.01" name="amount" placeholder="Amount" required>

<select class="form-control mb-2" name="status">
<option>Paid</option>
<option>Overdue</option>
</select>

<button class="btn btn-primary">Add</button>

</form>

</div>

</body>
</html>