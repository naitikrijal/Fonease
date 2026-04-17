<%@ page import="java.util.List" %>
<%@ page import="com.fonease.model.Phone" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Home - Fonease</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="navbar">
    <h2>Fonease</h2>
    <nav>
        <a href="${pageContext.request.contextPath}/home">Home</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </nav>
</header>

<div class="container">
    <h1>Available Phones</h1>

    <form action="${pageContext.request.contextPath}/search" method="get" class="search-box">
        <input type="text" name="query" placeholder="Search by phone name or brand">
        <button type="submit">Search</button>
    </form>

    <div class="grid">
        <%
            List<Phone> phones = (List<Phone>) request.getAttribute("phones");
            if (phones != null && !phones.isEmpty()) {
                for (Phone phone : phones) {
        %>
            <div class="card">
                <h3><%= phone.getName() %></h3>
                <p><strong>Brand:</strong> <%= phone.getBrand() %></p>
                <p><strong>Price:</strong> Rs. <%= phone.getPrice() %></p>
                <p><strong>Stock:</strong> <%= phone.getStock() %></p>
                <p><%= phone.getDescription() %></p>
            </div>
        <%
                }
            } else {
        %>
            <p>No phones found.</p>
        <%
            }
        %>
    </div>
</div>
</body>
</html>