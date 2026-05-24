package com.day3proj2.services;

import java.util.ArrayList;
import java.util.List;

import com.day3proj2.models.Ticket;

public class TicketService {
    private List<Ticket> tickets = new ArrayList<>();

    public void addTicket(Ticket ticket) {

        tickets.add(ticket);

        System.out.println("Ticket added successfully!");
    }

    public void displayTickets() {

        if (tickets.isEmpty()) {
            System.out.println("No tickets available.");
            return;
        }

        for (Ticket ticket : tickets) {
            ticket.displayDetails();
        }
    }
}