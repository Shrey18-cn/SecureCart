<!DOCTYPE html>
<html>
<head>
    <title>SecureCart Login</title>
    <style>
        body {
            font-family: Arial;
            background: #eef2f7;
            text-align: center;
            padding-top: 100px;
        }
        .login {
            background: white;
            width: 320px;
            margin: auto;
            padding: 30px;
            border-radius: 10px;
        }
        input, button {
            width: 90%;
            padding: 12px;
            margin: 10px;
        }
        button {
            background: #123b63;
            color: white;
            border: none;
            cursor: pointer;
        }
        .error { color: red; }
    </style>
</head>
<body>
    <div class="login">
        <h1>SecureCart</h1>
        <p>Sign in to continue</p>

        <% if ("1".equals(request.getParameter("error"))) { %>
            <p class="error">Invalid username or password!</p>
        <% } %>

        <form action="login" method="post">
            <input type="text" name="username" placeholder="Username" required>
            <input type="password" name="password" placeholder="Password" required>
            <button type="submit">Login</button>
        </form>
    </div>
</body>
</html>
