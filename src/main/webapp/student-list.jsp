<%@ page import="java.util.*,com.sms.model.Student"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Student Management System</title>

<!-- Google Font -->
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">

<!-- Font Awesome -->
<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"/>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Poppins',sans-serif;
}

body{
    background:#f5f7fb;
    padding:40px;
}

.container{
    width:95%;
    max-width:1300px;
    margin:auto;
}

.header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:30px;
}

.header h1{
    color:#2c3e50;
    font-size:32px;
}

.add-btn{
    background:#0d6efd;
    color:white;
    padding:12px 22px;
    text-decoration:none;
    border-radius:8px;
    transition:.3s;
}

.add-btn:hover{
    background:#0b5ed7;
}

.card{
    background:white;
    padding:25px;
    border-radius:12px;
    box-shadow:0 5px 15px rgba(0,0,0,.1);
}

table{
    width:100%;
    border-collapse:collapse;
}

thead{
    background:#0d6efd;
    color:white;
}

th,td{
    padding:15px;
    text-align:center;
}

tbody tr:nth-child(even){
    background:#f8f9fa;
}

tbody tr:hover{
    background:#eef4ff;
}

.edit-btn{
    background:#ffc107;
    color:black;
    padding:8px 15px;
    text-decoration:none;
    border-radius:6px;
    margin-right:8px;
}

.edit-btn:hover{
    background:#e0a800;
}

.delete-btn{
    background:#dc3545;
    color:white;
    padding:8px 15px;
    text-decoration:none;
    border-radius:6px;
}

.delete-btn:hover{
    background:#bb2d3b;
}

@media(max-width:900px){

table{
    display:block;
    overflow-x:auto;
}

.header{
    flex-direction:column;
    gap:20px;
}

}

</style>

</head>

<body>

<div class="container">

<div class="header">

<h1>
<i class="fa-solid fa-user-graduate"></i>
Student Management System
</h1>

<a href="new" class="add-btn">
<i class="fa-solid fa-plus"></i>
Add Student
</a>

</div>

<div class="card">

<table>

<thead>

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Mobile</th>
<th>Address</th>
<th>Course</th>
<th>Action</th>
</tr>

</thead>

<tbody>

<%
List<Student> list =
(List<Student>)request.getAttribute("listStudent");

if(list!=null){
for(Student s:list){
%>

<tr>

<td><%=s.getStdId()%></td>

<td><%=s.getStdName()%></td>

<td><%=s.getStdEmail()%></td>

<td><%=s.getStdMobile()%></td>

<td><%=s.getStdAddress()%></td>

<td><%=s.getStdCourse()%></td>

<td>

<a class="edit-btn"
href="edit?id=<%=s.getStdId()%>">

<i class="fa-solid fa-pen-to-square"></i>
Edit

</a>

<a class="delete-btn"
href="delete?id=<%=s.getStdId()%>"
onclick="return confirm('Delete Student?')">

<i class="fa-solid fa-trash"></i>
Delete

</a>

</td>

</tr>

<%
}
}
%>

</tbody>

</table>

</div>

</div>

</body>
</html>