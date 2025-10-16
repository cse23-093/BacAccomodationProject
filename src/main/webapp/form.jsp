<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="includes/header.jsp" %>
<link rel="stylesheet" href="<c:url value='/css/style.css'/>">

<!DOCTYPE html>
<html>
<head>
    <title>BAC Francistown – Student Accommodation Application</title>
</head>
<body>
<h2>BAC Francistown – Student Accommodation Application</h2>
<p>Please fill out this form to apply for campus accommodation. Ensure all details are correct before submitting.</p>

<form action="<c:url value='/student'/>" method="post">
    Student ID: <input type="text" name="studentId" required><br>
    First Name: <input type="text" name="firstName" required><br>
    Last Name: <input type="text" name="lastName" required><br>
    Gender:
    <input type="radio" name="gender" value="Male" required>Male
    <input type="radio" name="gender" value="Female">Female
    <input type="radio" name="gender" value="Other">Other<br>
    Next of Kin: <input type="text" name="nextOfKin"><br>
    Contact: <input type="text" name="contact"><br>
    Physical Address: <input type="text" name="physicalAddress"><br>
    Postal Address:<br>
    <textarea name="postalAddress"></textarea><br>
    Programme: <input type="text" name="programme"><br><br>
    <input type="submit" value="Submit">
</form>

<p><a href="<c:url value='/student'/>">View Applications</a></p>
</body>


</html>
<%@ include file="includes/footer.jsp" %>