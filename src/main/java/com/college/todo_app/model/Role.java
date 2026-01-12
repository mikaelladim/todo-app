package com.college.todo_app.model;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name; // π.χ. ROLE_MEMBER, ROLE_ADMIN

    public Role() {}
    public Role(String name) { this.name = name; }
    // Getters and Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}