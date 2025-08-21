package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ticket {
    private String passangerName;
    private String SourceLocation;
    private String DestinationLocation;

    @GeneratedValue(strategy = GenerationType.AUTO)
    @Id
    private Integer TickectId;

    private String email; // New email field

    public Ticket(String passangerName, String sourceLocation, String destinationLocation, Integer tickectId, String email) {
        super();
        this.passangerName = passangerName;
        this.SourceLocation = sourceLocation;
        this.DestinationLocation = destinationLocation;
        this.TickectId = tickectId;
        this.email = email;
    }

    public Ticket() {
        super();
    }

    // Getters and setters
    public String getPassangerName() {
        return passangerName;
    }

    public void setPassangerName(String passangerName) {
        this.passangerName = passangerName;
    }

    public String getSourceLocation() {
        return SourceLocation;
    }

    public void setSourceLocation(String sourceLocation) {
        this.SourceLocation = sourceLocation;
    }

    public String getDestinationLocation() {
        return DestinationLocation;
    }

    public void setDestinationLocation(String destinationLocation) {
        this.DestinationLocation = destinationLocation;
    }

    public Integer getTickectId() {
        return TickectId;
    }

    public void setTickectId(Integer tickectId) {
        this.TickectId = tickectId;
    }

    public Integer getId() {
        return TickectId;
    }

    public void setId(Integer id) {
        this.TickectId = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}