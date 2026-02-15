package com.realestateapp.users.api;

import com.realestateapp.users.domain.UserEntity;
import com.realestateapp.users.repo.UserRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/admin")
public class AdminUsersController {

    private final UserRepository userRepository;

    public AdminUsersController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public List<UserEntity> listAll() {
        return userRepository.findAll();
    }
}
