package org.example.jwtimplementation.service;

import lombok.RequiredArgsConstructor;
import org.example.jwtimplementation.entity.User;
import org.example.jwtimplementation.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> allUsers() {
        List<User> users = new LinkedList<>();
        this.userRepository.findAll().forEach(users::add);
        return users;
    }

}
