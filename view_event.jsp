<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.event.model.Event" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Events</title>

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/css/styles.css">
</head>

<body>
    <div class="container">
        <h1>Event Management System</h1>

        <div class="section">
            <h2>Events List</h2>

            <%
                List<Event> eventList =
                        (List<Event>) request.getAttribute("eventList");

                Event event =
                        (Event) request.getAttribute("event");
            %>

            <% if (eventList != null && !eventList.isEmpty()) { %>

                <table border="1" width="100%" cellpadding="10">
                    <tr>
                        <th>Event ID</th>
                        <th>Name</th>
                        <th>Date</th>
                        <th>Venue</th>
                        <th>Organizer</th>
                    </tr>

                    <% for (Event e : eventList) { %>
                        <tr>
                            <td><%= e.getId() %></td>
                            <td><%= e.getName() %></td>
                            <td><%= e.getDate() %></td>
                            <td><%= e.getVenue() %></td>
                            <td><%= e.getOrganizer() %></td>
                        </tr>
                    <% } %>

                </table>

            <% } else if (event != null) { %>

                <table border="1" width="100%" cellpadding="10">
                    <tr>
                        <th>Event ID</th>
                        <th>Name</th>
                        <th>Date</th>
                        <th>Venue</th>
                        <th>Organizer</th>
                    </tr>
                    <tr>
                        <td><%= event.getId() %></td>
                        <td><%= event.getName() %></td>
                        <td><%= event.getDate() %></td>
                        <td><%= event.getVenue() %></td>
                        <td><%= event.getOrganizer() %></td>
                    </tr>
                </table>

            <% } else { %>

                <p>No Events Available</p>

            <% } %>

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