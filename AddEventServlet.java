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

@WebServlet("/AddEventServlet")
public class AddEventServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("eventName");
        Date date = Date.valueOf(req.getParameter("eventDate"));
        String venue = req.getParameter("eventVenue");
        String organizer = req.getParameter("eventOrganizer");

        Event event = new Event(name, date, venue, organizer);

        EventDAO dao = new EventDAOImpl();
        boolean result = dao.addEvent(event);

        if (result) {
            res.getWriter().println("Event Added Successfully");
        } else {
            res.getWriter().println("Failed to Add Event");
        }
    }
}