<%@ page language="java"contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Event Home</title>

    <link rel="stylesheet" 
          href="<%= request.getContextPath() %>/css/styles.css">

    <style>
        .input-button {
            width: 100%;
        }
    </style>
</head>

<body>
    <div class="container">
        <h1>Event Management System</h1>

        <div class="section">
            <h2>Navigation</h2>

            <form action="add_event.jsp">
                <input type="submit" 
                       value="Add Event" 
                       class="input-button">
            </form>
            <br>

            <form action="<%= request.getContextPath() %>/ViewEventServlet" 
                  method="get">
                <input type="submit" 
                       value="View Events" 
                       class="input-button">
            </form>
            <br>

            <form action="update_event.jsp">
                <input type="submit" 
                       value="Update Event" 
                       class="input-button">
            </form>
            <br>

            <form action="delete_event.jsp">
                <input type="submit" 
                       value="Delete Event" 
                       class="input-button">
            </form>
            <br>

            <form action="search_event.jsp">
                <input type="submit" 
                       value="Search Event" 
                       class="input-button">
            </form>

        </div>
    </div>
</body>
</html>