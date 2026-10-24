package com.athidhi.controller;

import com.athidhi.entity.User;
import com.athidhi.model.UserRequest;
import com.athidhi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@Controller
@RequiredArgsConstructor
public class UserController {

    private final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    @PostMapping(path = "/addNewUser")
    public ResponseEntity<String> addNewUser(@RequestBody UserRequest userRequest){
        logger.info("Request received to add new User");
        logger.debug("Request received to add new user with details {}", userRequest);
        userService.saveUser(userRequest);
        return new ResponseEntity<>("Success", HttpStatus.OK);
    }

    @GetMapping(path = "/getUserById/{id}")
    public ResponseEntity<UserRequest> getUserById(@PathVariable String id){
        logger.info("Request received to get User by Id");
        return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK);
    }
}
