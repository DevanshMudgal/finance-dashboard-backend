package com.finance.finance_dashboard.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // already added (good)
public class User {

    @Id  // 🔥 MOST IMPORTANT
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private Status status;
}