package com.athidhi.service;

import com.athidhi.controller.UserController;
import com.athidhi.entity.User;
import com.athidhi.mapper.UserMapper;
import com.athidhi.model.UserRequest;
import com.athidhi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public void saveUser(UserRequest userRequest) {

        logger.info("Saving user to database");
        userRepository.save(userMapper.toEntity(userRequest));
        logger.info("User saved to DB successfully");
        logger.debug("User saved to DB successfully with details {}", userMapper.toEntity(userRequest));

    }

    public UserRequest getUserById(String id){
        User user = userRepository.getReferenceById(id);
        return userMapper.toEntity(user);
    }


}
