<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Delete Event</title>

    <link rel="stylesheet"href="<%= request.getContextPath() %>/css/styles.css">
</head>

<body>
    <div class="container">
        <h1>Event Management System</h1>

        <div class="section">
            <h2>Delete Event</h2>

            <form action="<%= request.getContextPath() %>/DeleteEventServlet" 
                  method="post">

                <label>Delete By Event Id</label><br>
                <input type="text" 
                       name="eventId" 
                       placeholder="Enter Event ID"><br><br>

                <input type="submit" 
                       value="Delete" 
                       class="input-button">
            </form>

            <br>

            <form action="index.jsp">
                <input type="submit" 
                       value="Home" 
                       class="input-button">
            </form>

        </div>
    </div>
</body>
</html>