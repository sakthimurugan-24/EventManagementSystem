package com.event.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.event.dao.EventDAO;
import com.event.dao.EventDAOImpl;

@WebServlet("/DeleteEventServlet")
public class DeleteEventServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("eventId"));

        EventDAO dao = new EventDAOImpl();
        boolean result = dao.deleteEvent(id);

        if (result) {
            res.getWriter().println("Event Deleted Successfully");
        } else {
            res.getWriter().println("Failed to Delete Event");
        }
    }
}