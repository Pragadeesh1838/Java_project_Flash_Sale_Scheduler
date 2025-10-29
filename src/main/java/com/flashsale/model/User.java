package com.flashsale.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;
    private String name;
    @Column(unique = true)
    private String email;
    private String password;
    private String role; // Customer / Admin

    @Column(name = "join_date", updatable = false)
    private LocalDateTime joinDate;
    
    @OneToMany(mappedBy = "user")
    private List<Order> orders;

    @PrePersist
    protected void onCreate() {
        joinDate =LocalDateTime.now();
    }
}