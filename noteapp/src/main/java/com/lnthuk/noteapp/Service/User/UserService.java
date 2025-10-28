package com.lnthuk.noteapp.Service.User;
import com.lnthuk.noteapp.entity.User;
import org.springframework.stereotype.Service;

@Service

public interface UserService {
    User register(User user);
    User login(User user);
}
