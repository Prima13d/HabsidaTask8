package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.model.User;
import java.util.List;


@Service
public interface UserService {

    void saveUser(String userFirstName, String userFamilyName);

    void removeUserById(long id);

    List<User> getAllUsers();

    void cleanUsersTable();

    User getUserById(long id);

    void updateUser(long id, String firstName, String familyName);



}
