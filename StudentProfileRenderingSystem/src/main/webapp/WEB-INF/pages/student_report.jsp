<%@ page isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Report</title>

<style>

body{
    font-family: Arial, sans-serif;
    background-color:#f4f4f4;
}

h2{
    text-align:center;
    color:#333;
    margin-top:30px;
}

table{
    width:80%;
    margin:auto;
    border-collapse:collapse;
    background:white;
    box-shadow:0px 0px 10px gray;
}

th{
    background:#4CAF50;
    color:white;
    padding:12px;
}

td{
    padding:10px;
    text-align:center;
}

tr:nth-child(even){
    background:#f2f2f2;
}

tr:hover{
    background:#ddd;
    transition:0.3s;
}

.pass{
    color:green;
    font-weight:bold;
}

.fail{
    color:red;
    font-weight:bold;
}

</style>

</head>

<body>

<h2>Student Report Card</h2>

<table border="1">

<tr>
    <th>Student ID</th>
    <th>Student Name</th>
    <th>Course</th>
    <th>Total</th>
    <th>Average</th>
    <th>Grade</th>
</tr>

<c:forEach var="student" items="${StudentList}">

<tr>
    <td>${student.SId}</td>
    <td>${student.SName}</td>
    <td>${student.course}</td>
    <td>${student.total}</td>
    <td>${student.avg}</td>

    <td class="${student.grade == 'Fail' ? 'fail' : 'pass'}">
        ${student.grade}
    </td>

</tr>

</c:forEach>

</table>

</body>
</html>