<%@ page language="java" contentType="text/html; charset=UTF-8"%>

<html>
<head>
<title>Student Form</title>
</head>
<body>

<h2>Student Registration</h2>

<form action="${student != null ? 'update' : 'insert'}" method="post">

<input type="hidden" name="id"
value="${student.stdId}">

Name:
<input type="text" name="name"
value="${student.stdName}">
<br><br>

Email:
<input type="email" name="email"
value="${student.stdEmail}">
<br><br>

Mobile:
<input type="text" name="mobile"
value="${student.stdMobile}">
<br><br>

Address:
<input type="text" name="address"
value="${student.stdAddress}">
<br><br>

Course:
<input type="text" name="course"
value="${student.stdCourse}">
<br><br>

<button type="submit">Save</button>

</form>

</body>
</html>