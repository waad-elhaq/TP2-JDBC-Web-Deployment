<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
</head>
<body>
<h1>Student list</h1>

<c:if test="${empty param.name}">
    <p>No name parameter provided.</p>
</c:if>

<c:if test="${not empty param.name}">
    <p>Name: <strong><c:out value="${param.name}" /></strong></p>
</c:if>

<c:set var="labTitle" value="Je suis waad" />
<p>Variable: <c:out value="${labTitle}" /></p>

<ul>
    <c:forEach var="i" begin="1" end="5">
        <li>Item ${i}</li>
    </c:forEach>
</ul>
</body>
</html>