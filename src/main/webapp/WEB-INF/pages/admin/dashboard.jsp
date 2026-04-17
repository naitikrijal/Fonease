<%@ page import="java.util.List" %>
<%@ page import="com.fonease.model.Phone" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - Fonease</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="navbar">
    <h2>Admin Dashboard</h2>
    <nav>
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </nav>
</header>

<div class="container">
    <h1>Manage Phones</h1>

    <div class="card">
        <h2>Add New Phone</h2>
        <form action="${pageContext.request.contextPath}/admin/add-phone" method="post">
            <input type="text" name="name" placeholder="Phone Name" required>
            <input type="text" name="brand" placeholder="Brand" required>
            <input type="number" step="0.01" name="price" placeholder="Price" required>
            <input type="number" name="stock" placeholder="Stock" required>
            <textarea name="description" placeholder="Description" required></textarea>
            <button type="submit">Add Phone</button>
        </form>
    </div>

    <div class="card">
        <h2>Phone List</h2>
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Brand</th>
                <th>Price</th>
                <th>Stock</th>
                <th>Action</th>
            </tr>
            <%
                List<Phone> phones = (List<Phone>) request.getAttribute("phones");
                if (phones != null) {
                    for (Phone phone : phones) {
            %>
            <tr>
                <td><%= phone.getId() %></td>
                <td><%= phone.getName() %></td>
                <td><%= phone.getBrand() %></td>
                <td><%= phone.getPrice() %></td>
                <td><%= phone.getStock() %></td>
                <td>
                    <a class="danger-btn"
                       href="${pageContext.request.contextPath}/admin/delete-phone?id=<%= phone.getId() %>"
                       onclick="return confirm('Delete this phone?');">
                        Delete
                    </a>
                </td>
            </tr>
            <%
                    }
                }
            %>
        </table>
    </div>
</div>
</body>
</html>