package org.storage;

import org.model.food.Food;
import org.model.ticket.Ticket;
import org.model.transport.Transport;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static final Ticket ticket = new Ticket();
    public static final List<Food> foods = new ArrayList<>();
    public static final List<Transport> transports = new ArrayList<>();
    public static final List<String> orderedTrips = new ArrayList<>();

    public static String currentUser = null;
    public static boolean isAdmin = false;
}