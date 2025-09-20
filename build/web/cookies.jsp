<%@ page session="true" %>
<%@ page import="jakarta.servlet.http.Cookie" %>
<html>
<head>
    <title>Cookies</title>
    <link rel="stylesheet" type="text/css" href="styles/main.css">
</head>
<body>
    <h2>Cookies</h2>
    <p>Here's a table with all of the cookies that this browser is sending to the current server.</p>
    <table border="1">
        <tr>
            <th>Name</th>
            <th>Value</th>
        </tr>
        <%
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie ck : cookies) {
        %>
            <tr>
                <td><%= ck.getName() %></td>
                <td><%= ck.getValue() %></td>
            </tr>
        <%
                }
            }
        %>
    </table>

    <br>
    <a href="index.jsp">View list of albums</a><br>
    <a href="download.jsp">Back to download</a>
</body>
</html>
