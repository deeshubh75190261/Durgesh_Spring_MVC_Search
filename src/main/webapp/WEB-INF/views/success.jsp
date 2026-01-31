<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Success page</title>
</head>
<body>
	<h1>${student }</h1>

	<h4>************************************</h4>
	<h3>Student name is ${student.name }</h3>
	<h3>Student id is ${student.id }</h3>
	<h3>Student DOB is ${student.date }</h3>
	<h3>Student Courses is ${student.cources }</h3>
	<h3>Student gender is ${student.gender }</h3>
	<h3>Student type is ${student.type }</h3>
	<hr>
	<h3>Student address street is ${student.address.street }</h3>
	<h3>Student address city is ${student.address.city }</h3>
</body>
</html>