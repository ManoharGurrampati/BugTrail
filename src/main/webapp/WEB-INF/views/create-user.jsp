<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Create User - BugTrail</title>
<style>
* {
	box-sizing: border-box;
	margin: 0;
	padding: 0;
}

body {
	font-family: Arial, sans-serif;
	background: #e5e5e5;
	color: #111;
}

header {
	background: #111;
	color: #fff;
	text-align: center;
	padding: 18px 30px;
	font-size: 30px;
}

main {
	max-width: 480px;
	margin: 30px auto;
	padding: 30px;
	background: #fff;
	border: 1px solid #bbb;
	border-radius: 8px;
}

h2 {
	margin-bottom: 12px;
}

.message {
	min-height: 20px;
	margin-bottom: 12px;
	font-weight: bold;
}

.error {
	color: #c00000;
}

.success {
	color: #1b7f2a;
}

label {
	display: block;
	margin-bottom: 4px;
}

input, select {
	width: 100%;
	padding: 10px;
	margin-bottom: 14px;
	border: 1px solid #999;
	border-radius: 4px;
	font-size: 16px;
}

button {
	width: 100%;
	padding: 12px;
	background: #111;
	color: #fff;
	border: none;
	border-radius: 4px;
	font-size: 16px;
	cursor: pointer;
}

button:hover {
	background: #444;
}

a {
	display: inline-block;
	margin-top: 14px;
	color: #111;
}

@media ( max-width : 520px) {
	header {
		font-size: 28px;
	}
	main {
		margin: 15px;
		padding: 20px;
	}
}
</style>
</head>
<body>
	<header>BugTrail - A mini Jira tool</header>

	<main>
		<h2>Create User</h2>
		<p class="message">
			<span class="error"><c:out value="${error}" /></span>
			<c:if test="${param.created == 'true'}">
				<span class="success">User created successfully.</span>
			</c:if>
		</p>

		<form action="${pageContext.request.contextPath}/admin/users/create"
			method="post">
			<label for="fullname">Full name</label> <input type="text"
				id="fullname" name="fullname" maxlength="100" required> <label
				for="username">Username</label> <input type="text" id="username"
				name="username" maxlength="100" required> <label for="email">Email</label>
			<input type="email" id="email" name="email" maxlength="150" required>

			<label for="password">Starting password</label> <input
				type="password" id="password" name="password" minlength="8"
				maxlength="72" autocomplete="new-password" required> <label
				for="role">Role</label> <select id="role" name="role" required>
				<option value="">Select a role</option>
				<option value="ADMIN">Admin</option>
				<option value="MANAGER">Manager</option>
				<option value="DEVELOPER">Developer</option>
				<option value="TESTER">Tester</option>
			</select>

			<button type="submit">Create user</button>
		</form>

		<a href="${pageContext.request.contextPath}/home">Back to home</a>
	</main>
</body>
</html>