package com.examly.springapp.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long ticketId;

    private String subject;
    private String description;
    private String status;
    private String assignedTo;
    @ManyToOne
    private Category category;

    public Ticket() {}

    public Ticket(String subject,String description,String status,String assignedTo,Category category){
        this.subject=subject;
        this.description=description;
        this.status=status;
        this.assignedTo=assignedTo;
        this.category=category;
    }
    public long getTicketId(){
        return ticketId;
    }
    public void setTicketId(Long ticketId){
        this.ticketId=ticketId;
    }

    public String getSubject(){
        return subject;
    }
    public void setSubject(String subject){
        this.subject=subject;
    }

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description=description;
    }

    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }

    public String getAssignedTo(){
        return assignedTo;
    }
    public void setAssignedTo(String assignedTo){
        this.assignedTo=assignedTo;
    }

    public Category getCategory(){
        return category;
    }
    public void setCategory(Category category){
        this.category=category;
    }
}
