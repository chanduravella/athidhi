package com.athidhi.model;

import lombok.Data;

import java.util.List;

@Data
public class UserRequest {
    private String userName;
    private String email;
    private String phone;
    private List<HostelRequest> hostels;

}
