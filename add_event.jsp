<%@ page language="java" 
         contentType="text/html; charset=UTF-8" 
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Event</title>

    <link rel="stylesheet" 
          href="<%= request.getContextPath() %>/css/styles.css">
</head>

<body>
    <div class="container">
        <h1>Event Management System</h1>

        <div class="section">
            <h2>Add Event</h2>

            <form action="<%= request.getContextPath() %>/AddEventServlet" 
                  method="post">

                <label>Event Name</label><br>
                <input type="text" name="eventName"><br>

                <label>Date</label><br>
                <input type="date" name="eventDate"><br>

                <label>Venue</label><br>
                <input type="text" name="eventVenue"><br>

                <label>Organizer</label><br>
                <input type="text" name="eventOrganizer"><br><br>

                <input type="submit" 
                       value="Add" 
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