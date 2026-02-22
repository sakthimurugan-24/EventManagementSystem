package com.event.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.event.dao.EventDAO;
import com.event.dao.EventDAOImpl;
import com.event.model.Event;

@WebServlet("/SearchEventServlet")
public class SearchEventServlet extends HttpServlet {

    private EventDAO eventDAO;

    @Override
    public void init() {
        eventDAO = new EventDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("eventId"));

        Event event = eventDAO.getEventById(id);

        request.setAttribute("event", event);

        request.getRequestDispatcher("view/view_events.jsp")
               .forward(request, response);
    }
}