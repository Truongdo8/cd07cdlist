<%@ page session="true" %>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="styles/main.css">
</head>
<body>
    <h2>Please Login</h2>
    <form action="LoginServlet" method="post">
        Email: <input type="email" name="email"><br>
        FirstName: <input type="text" name="firstname"><br>
        LastName: <input type="text" name="lastname"><br>
        <input type="submit" value="Login">
    </form>
</body>
</html>
