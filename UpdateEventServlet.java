package com.event.servlet;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.event.dao.EventDAO;
import com.event.dao.EventDAOImpl;
import com.event.model.Event;

@WebServlet("/UpdateEventServlet")
public class UpdateEventServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("eventId"));
        String name = req.getParameter("eventName");
        Date date = Date.valueOf(req.getParameter("eventDate"));
        String venue = req.getParameter("eventVenue");
        String organizer = req.getParameter("eventOrganizer");

        Event event = new Event(id, name, date, venue, organizer);

        EventDAO dao = new EventDAOImpl();
        boolean result = dao.updateEvent(event);

        if (result) {
            res.getWriter().println("<h3>Event Updated Successfully</h3>");
        } else {
            res.getWriter().println("<h3>Failed to Update Event</h3>");
        }
    }
}