package com.athidhi.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String userName;
    private String email;
    private String phone;
    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "user_hostel",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "hostel_id")

    )
    private List<Hostel> hostels;
}
