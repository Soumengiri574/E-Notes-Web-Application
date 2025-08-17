package com.example.E_Notes_project.config;

import com.example.E_Notes_project.entity.User;
import com.example.E_Notes_project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepo; //To check the email is present in the database


    @Override
    public CustomUser loadUserByUsername(String username) throws UsernameNotFoundException {
        // Logic to load user by username from the database
        // For example, you can use a UserRepository to find the user
        // and then return a CustomUser object.

        // Placeholder for actual user loading logic
        User user = userRepo.findByEmail(username);

        if(user==null){
            throw new UsernameNotFoundException("User not found with username: ");
        }else{
            return new CustomUser(user);
        }
    }
}
