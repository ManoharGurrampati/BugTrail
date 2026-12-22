<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>BugTrail - Login</title>
<style>
  body {
    margin: 0;
    min-height: 100vh;
    display: flex;
    flex-direction: column;
    font-family: Arial, sans-serif;
    background: #ececec;
    color: #111;
  }

  /* Top bar */
  header {
    background: #111;
    color: #fff;
    padding: 18px 30px;
    font-size: 30px;
    text-align: center;
  }

  /* Everything under the top bar sits in the middle of the screen */
  #page {
    flex: 1;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    padding: 20px 0;
  }

  /* Heading box: the text is centered, so the space is equal on all four sides */
  #banner {
    box-sizing: border-box;
    width: 90%;
    max-width: 900px;
    margin: 0 0 20px 0;
    padding: 30px;
    background: #d9d9d9;
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    text-align: center;
  }

  #banner h2 {
    margin: 0;
    font-size: 30px;
  }

  /* Logo (40%) and form (60%) side by side */
  #main {
    width: 90%;
    max-width: 900px;
    display: flex;
    gap: 20px;
  }

  /* Same light gray as the logo picture, so the picture blends in */
  #logoBox {
    flex: 4;
    background: #f6f6f6;
    border: 1px solid #ccc;
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 20px;
  }

  #logoBox img {
    display: block;
    max-width: 100%;
    height: auto;
  }

  form {
    flex: 6;
    box-sizing: border-box;
    padding: 30px;
    background: #fff;
    border: 1px solid #bbb;
    border-radius: 8px;
    display: flex;
    flex-direction: column;
    justify-content: center;
  }

  /* Error line: empty means it is not shown at all */
  #error {
    margin: 0 0 15px 0;
    padding: 10px;
    background: #f3f3f3;
    border-left: 4px solid #111;
    font-size: 14px;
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

  /* Tablets and phones: stack them, form first, logo below */
  @media (max-width: 700px) {
    #main {
      flex-direction: column-reverse;
    }
    form, #logoBox {
      flex: none;
    }
    form {
      order: -1;
    }
    #logoBox img {
      max-width: 60%;
    }
  }

  /* Small phones: tighter spacing and smaller text */
  @media (max-width: 480px) {
    header {
      padding: 14px 15px;
      font-size: 18px;
    }
    #banner {
      padding: 20px;
    }
    #banner h2 {
      font-size: 24px;
    }
    form {
      padding: 20px;
    }
  }
</style>
</head>
<body>

<header>BugTrail - A mini Jira tool</header>

<div id="page">
  <div id="banner">
    <h2>Login Page</h2>
  </div>

  <div id="main">
    <div id="logoBox">
      <img src="${pageContext.request.contextPath}/images/BugTrail_Logo.jpg" alt="BugTrail logo">
    </div>

    <form action="${pageContext.request.contextPath}/login" method="post">
      <!-- The servlet's message (request attribute "errorMessage") shows here. No message = empty = hidden. -->
      <p id="error">${errorMessage}</p>

      <label for="username">Username</label>
      <input type="text" id="username" name="username" placeholder="Enter your username">

      <label for="password">Password</label>
      <input type="password" id="password" name="password" placeholder="Enter your password">

      <button type="submit">Log in</button>
    </form>
  </div>
</div>

</body>
</html>
