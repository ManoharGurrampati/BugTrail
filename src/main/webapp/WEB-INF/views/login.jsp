<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>BugTrail - Login</title>
<style>
body {
	margin: 0;
	font-family: Arial, sans-serif;
	background: #ececec;
	color: #111;
}

/* Top bar */
header {
	background: #111;
	color: #fff;
	padding: 18px 30px;
	font-size: 20px;
}

/* Heading box (the jumbotron look) */
#banner {
	box-sizing: border-box;
	width: 90%;
	max-width: 900px;
	margin: 40px auto 20px auto;
	padding: 30px;
	background: #d9d9d9;
	border-radius: 8px;
}

#banner h2 {
	margin: 0;
	font-size: 30px;
}

/* Form (60%) and logo (40%) side by side */
#main {
	width: 90%;
	max-width: 900px;
	margin: 0 auto 40px auto;
	display: flex;
	gap: 20px;
}

form {
	flex: 6;
	box-sizing: border-box;
	padding: 30px;
	background: #fff;
	border: 1px solid #bbb;
	border-radius: 8px;
}

#logoBox {
	flex: 4;
	background: #d9d9d9;
	border-radius: 8px;
	display: flex;
	align-items: center;
	justify-content: center;
	padding: 20px;
}

/* Space for your logo. Later, replace the whole #logoSpace div with:
     <img src="${pageContext.request.contextPath}/images/logo.png" alt="BugTrail logo"> */
#logoSpace {
	width: 160px;
	height: 160px;
	border: 2px dashed #666;
	display: flex;
	align-items: center;
	justify-content: center;
	font-size: 14px;
	color: #555;
	background: #eee;
}

#logoBox img {
	max-width: 100%;
	height: auto;
}

/* Error line: empty means it is not shown at all */
#error {
	margin: 0 0 15px 0;
	padding: 10px;
	background: #f3f3f3;
	border-left: 4px solid #111;
	font-size: 14px;
	color: red;
}

#error:empty {
	display: none;
}

label {
	display: block;
	margin-bottom: 6px;
	font-size: 14px;
}

input {
	width: 100%;
	box-sizing: border-box;
	padding: 10px;
	margin-bottom: 18px;
	border: 1px solid #888;
	border-radius: 4px;
	font-size: 16px;
}

input:focus {
	outline: 2px solid #111;
}

button {
	width: 100%;
	padding: 11px;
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

/* Tablets and phones: stack the form and logo one below the other */
@media ( max-width : 700px) {
	#main {
		flex-direction: column;
	}
	form, #logoBox {
		flex: none;
	}
}

/* Small phones: tighter spacing and smaller text */
@media ( max-width : 480px) {
	header {
		padding: 14px 15px;
		font-size: 18px;
	}
	#banner {
		margin-top: 20px;
		padding: 20px;
	}
	#banner h2 {
		font-size: 24px;
	}
	form {
		padding: 20px;
	}
	#logoSpace {
		width: 120px;
		height: 120px;
	}
}
</style>
</head>
<body>

	<header>BugTrail - A mini Jira tool</header>

	<div id="banner">
		<h2>Login Page</h2>
	</div>

	<div id="main">
		<div id="logoBox">
			<div id="logoSpace">Logo here</div>
		</div>
		<form action="${pageContext.request.contextPath}/login" method="post">
			<!-- The servlet's message (request attribute "errorMessage") shows here. No message = empty = hidden. -->
			<p id="error">${errorMessage}</p>

			<label for="username">Username</label> <input type="text"
				id="username" name="username" placeholder="Enter your username"> <label for="password">Password</label>
			<input type="password" id="password" name="password" placeholder="Enter your password">

			<button type="submit">Log in</button>
		</form>


	</div>

</body>
</html>
