<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Add student</h1>

    <form action="${pageContext.request.contextPath}/student/addaction">
        <h1>
            Enter name <input type="text" name = "name">
            <br>
            Enter address <input type="text" name = "address">
            <br>
            Enter age <input type="number" name="age">
            <br>
            <input type="submit" value="save">
            <br>
        </h1>
    </form>
</body>
</html>