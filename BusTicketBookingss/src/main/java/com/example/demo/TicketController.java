package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class TicketController {
	@Autowired
	 private TicketService ticketService;
	
	
	@PostMapping("/add")
    public Ticket createTicket(@RequestBody Ticket ticketObject) {
        return ticketService.createTicket(ticketObject);
    }
	
	@GetMapping("/all")
    public ResponseEntity<Iterable<Ticket>> getAllTickets() {
        Iterable<Ticket> tickets = ticketService.getAllIterable();
        return ResponseEntity.ok(tickets);  
    }
    @GetMapping("/{ticketId}") 
    public Ticket getTicket(@PathVariable("ticketId") Integer ticketId) {
        return ticketService.getTicket(ticketId);  
    }
    
    @DeleteMapping("/{ticketId}")
    public ResponseEntity<?> deleteTicket(@PathVariable("ticketId") Integer ticketId) {
        ticketService.deleteTicket(ticketId);
        return ResponseEntity.ok().build();
    }
    @PutMapping("/{ticketId}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable("ticketId") Integer ticketId, @RequestBody Ticket updatedTicket) {
        Ticket ticket = ticketService.updateTicket(ticketId, updatedTicket);
        return ResponseEntity.ok(ticket);
    }
    @PutMapping("/{ticketId}/email")
    public ResponseEntity<Ticket> updateEmail(
            @PathVariable("ticketId") Integer ticketId,
            @RequestBody String newEmail) {
        Ticket updatedTicket = ticketService.updateEmail(ticketId, newEmail);
        return ResponseEntity.ok(updatedTicket);
    }
    
    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("ticket", new Ticket());
        return "ticket";
    }
    
    @PostMapping("/book")
    public String bookTicket(@ModelAttribute Ticket ticket, Model model) {
        ticketService.createTicket(ticket); // Save ticket
        model.addAttribute("message", "Ticket booked successfully!");
        return "ticket"; // Show confirmation on the same page
    }


    }