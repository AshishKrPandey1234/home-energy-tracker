package com.ashish.user_service.service;

import com.ashish.user_service.dto.UserDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {
    public UserDto createUser(UserDto input) {
        log.info("creating user:{}", input);
        return input;
    }
}