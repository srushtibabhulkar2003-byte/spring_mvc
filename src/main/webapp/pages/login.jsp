<html>
<head>
    <title>Login</title>
</head>

<body>
    ${message}
    <form action="/login-user">
        <label>Username :</label>
        <input type="text" name="username" />
        <br><br>
        <label>Password :</label>
        <input type="text" name="password" />
        <br><br>
        <input type="submit" value="Login" />
		<a href="/register-page"> Click here to register </a>
    </form>
</body>
</html>