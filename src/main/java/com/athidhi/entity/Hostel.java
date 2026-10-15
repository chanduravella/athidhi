package com.athidhi.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "hostels")
public class Hostel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long hostelId;
    private String hostelName;
    private int capacity;
    private int totalRooms;

    @ManyToMany(mappedBy = "hostels")
    private List<User> users;
}
