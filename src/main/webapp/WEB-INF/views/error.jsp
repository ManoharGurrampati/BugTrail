<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>BugTrail - Error</title>
<style>
body {
	margin: 0;
	font-family: Arial, sans-serif;
	background: #ececec;
	color: #111;
}

header {
	background: #111;
	color: #fff;
	padding: 18px 30px;
	font-size: 30px;
	text-align: center;
}

#box {
	box-sizing: border-box;
	width: 90%;
	max-width: 600px;
	margin: 60px auto;
	padding: 30px;
	background: #fff;
	border: 1px solid #bbb;
	border-radius: 8px;
}

#box h2 {
	margin: 0 0 15px 0;
	font-size: 28px;
}

#box p {
	margin: 0 0 25px 0;
	font-size: 16px;
	line-height: 1.5;
}

#box a {
	display: inline-block;
	padding: 11px 24px;
	background: #111;
	color: #fff;
	text-decoration: none;
	border-radius: 4px;
	font-size: 16px;
}

#box a:hover {
	background: #444;
}

@media ( max-width : 480px) {
	header {
		padding: 14px 15px;
		font-size: 18px;
	}
	#box {
		margin: 30px auto;
		padding: 20px;
	}
	#box h2 {
		font-size: 24px;
	}
}
</style>
</head>
<body>

	<header>BugTrail - A mini Jira tool</header>

	<div id="box">
		<h2>Something went wrong</h2>
		<p>The server could not complete your request. Wait a few minutes
			and try again. If the problem continues, contact your administrator.</p>
		<a href="${pageContext.request.contextPath}/login">Back to login</a>
	</div>

</body>
</html>
