package com.examly.springapp.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class User{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // @JsonProperty("id")
    private long userId;
    private String username;
    private String email;
    private String role;
    private String fullName;
    public User() {}
    public User(String username,String email, String role,String fullName){
        this.username=username;
        this.email=email;
        this.role=role;
        this.fullName=fullName;
    }
    @JsonIgnore
    public long getUserId(){
        return userId;
    }
    public void setUserId(Long userId){
        this.userId=userId;
    }
    @JsonProperty("id")
    public long getId(){
        return userId;
    }
    public void setId(long id){
        this.userId=userId;
    }
    public String getUserName(){
        return username;
    }
    public void setUserName(String username){
        this.username=username;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getRole(){
        return role;
    }
    public void setRole(String role){
        this.role=role;
    }

    public String getFullName(){
        return fullName;
    }
    public void setFullName(String fullName){
        this.fullName=fullName;
    }
}
