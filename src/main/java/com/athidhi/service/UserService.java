package com.athidhi.service;

import com.athidhi.entity.User;
import com.athidhi.model.UserRequest;
import com.athidhi.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User saveUser(UserRequest userRequest){
        User newUser = new User();
        newUser.setUserName(userRequest.getUserName());
        newUser.setEmail(userRequest.getEmail());
        newUser.setPhone(userRequest.getPhone());
        newUser.setHostels(userRequest.getHostels());

        userRepository.save(newUser);
        return newUser;
    }


}
