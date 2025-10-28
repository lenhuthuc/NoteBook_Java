package com.lnthuk.noteapp.Service.User;
import com.lnthuk.noteapp.entity.User;
import com.lnthuk.noteapp.reposity.UserReposity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service

public class UserServiceIpm implements UserService {
    @Autowired
    private UserReposity userReposity;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public User register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userReposity.save(user);
        return user;
    }

    @Override
    public User login(@RequestBody User user) {
        User existingUser = userReposity.findByUsername(user.getUsername());
        if (existingUser != null && passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return existingUser;
        } else {
            throw new RuntimeException("Invalid username or password");
        }
    }
}
