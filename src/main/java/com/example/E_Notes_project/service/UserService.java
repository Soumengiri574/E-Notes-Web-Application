package com.example.E_Notes_project.service;

import com.example.E_Notes_project.entity.User;

public interface UserService {


    public User saveUser(User user);

    public boolean existEmailCheck(String email);


}
