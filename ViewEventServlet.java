package com.event.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.event.dao.EventDAO;
import com.event.dao.EventDAOImpl;
import com.event.model.Event;

@WebServlet("/ViewEventServlet")
public class ViewEventServlet extends HttpServlet {

    private EventDAO eventDAO;

    @Override
    public void init() {
        eventDAO = new EventDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Event> eventList = eventDAO.getAllEvents();

        request.setAttribute("eventList", eventList);

        RequestDispatcher rd =
                request.getRequestDispatcher("view/view_events.jsp");

        rd.forward(request, response);
    }
}