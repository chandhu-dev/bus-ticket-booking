package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    @Autowired
    private Ticketdao ticketDemo;

  //create Ticket
    public Ticket createTicket(Ticket ticketObject) {
        return ticketDemo.save(ticketObject);
    }

    //Get all tickets
    public Iterable<Ticket> getAllIterable() {
        return ticketDemo.findAll();
 }
   //Get the single ticket
    public Ticket getTicket(Integer ticketId) {
    	return ticketDemo.findById(ticketId).orElse(new Ticket());
    }
    
 // Delete a ticket by its ID
    public void deleteTicket(Integer ticketId) {
    	ticketDemo.deleteById(ticketId);
    }
    public Ticket updateTicket(Integer ticketId, Ticket updatedTicket) {
        return ticketDemo.findById(ticketId).map(ticket -> {
            // Ensure the ticket ID remains unchanged
            updatedTicket.setId(ticketId);
            return ticketDemo.save(updatedTicket); // Save and return the updated ticket
        }).orElseThrow(() -> new TicketNotFoundException("Ticket not found with ID: " + ticketId));
    }
    
    public Ticket updateEmail(Integer ticketId, String newEmail) {
        return ticketDemo.findById(ticketId).map(ticket -> {
            ticket.setEmail(newEmail);
            return ticketDemo.save(ticket);
        }).orElseThrow(() -> new TicketNotFoundException("Ticket not found with ID: " + ticketId));
    }

}