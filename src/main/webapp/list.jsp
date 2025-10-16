<%@ include file="includes/header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<link rel="stylesheet" href="<c:url value='/css/style.css'/>">
<!DOCTYPE html>
<html>
<head>
    <title>Student Applications</title>
</head>
<body>
<h2>Student Applications</h2>

<c:if test="${not empty flash}">
    <div style="color: green; font-weight: bold;">${flash}</div>
</c:if>

<table border="1" cellpadding="5">
    <tr>
        <th>Student ID</th><th>First Name</th><th>Last Name</th>
        <th>Gender</th><th>Next of Kin</th><th>Contact</th>
        <th>Physical Address</th><th>Postal Address</th><th>Programme</th>
    </tr>
    <c:forEach var="s" items="${students}">
        <tr>
            <td>${s.studentId}</td>
            <td>${s.firstName}</td>
            <td>${s.lastName}</td>
            <td>${s.gender}</td>
            <td>${s.nextOfKin}</td>
            <td>${s.contact}</td>
            <td>${s.physicalAddress}</td>
            <td>${s.postalAddress}</td>
            <td>${s.programme}</td>
        </tr>
    </c:forEach>
</table>

<p><a href="<c:url value='/form.jsp'/>">Back to Form</a></p>
</body>


</html>
<%@ include file="includes/footer.jsp" %>
