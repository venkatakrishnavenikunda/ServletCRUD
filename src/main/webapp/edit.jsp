<!DOCTYPE html>
<html>
<body>

<h3>Update Employee Details</h3>

<form action="edit" method="post">


    <input type="hidden" name="id" value="${id}">

    New Name:<input type="text" name="name" required><br><br>

    New Department: <input type="text" name="department" required><br><br>

    <input type="submit" value="Update">

</form>

</body>
</html>
