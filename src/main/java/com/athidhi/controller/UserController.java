package com.athidhi.controller;

import com.athidhi.model.UserRequest;
import com.athidhi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping(path = "/addNewUser")
    public ResponseEntity<String> addNewUser(@RequestBody UserRequest userRequest){
        userService.saveUser(userRequest);
        return new ResponseEntity<String>("Success", HttpStatus.OK);
    }
}
