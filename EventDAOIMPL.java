package com.event.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.event.model.Event;
import com.event.util.DBConnection;

public class EventDAOImpl implements EventDAO {

    @Override
    public boolean addEvent(Event event) {
        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String query = "INSERT INTO events (name, date, venue, organizer) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, event.getName());
            pst.setDate(2, event.getDate());
            pst.setString(3, event.getVenue());
            pst.setString(4, event.getOrganizer());

            int rows = pst.executeUpdate();
            status = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean deleteEvent(int id) {
        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String query = "DELETE FROM events WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            status = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean updateEvent(Event event) {
        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String query = "UPDATE events SET name=?, date=?, venue=?, organizer=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, event.getName());
            pst.setDate(2, event.getDate());
            pst.setString(3, event.getVenue());
            pst.setString(4, event.getOrganizer());
            pst.setInt(5, event.getId());

            int rows = pst.executeUpdate();
            status = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public List<Event> getAllEvents() {
        List<Event> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String query = "SELECT * FROM events";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Event event = new Event(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("date"),
                        rs.getString("venue"),
                        rs.getString("organizer")
                );

                list.add(event);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Event getEventById(int id) {
        Event event = null;

        try (Connection con = DBConnection.getConnection()) {

            String query = "SELECT * FROM events WHERE id=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                event = new Event(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("date"),
                        rs.getString("venue"),
                        rs.getString("organizer")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return event;
    }
}