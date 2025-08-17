package com.example.E_Notes_project.service;

import com.example.E_Notes_project.entity.User;
import com.example.E_Notes_project.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Service
public class UserServiceImpl implements UserService{


    @Autowired
    private UserRepository userRepo;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;//this is used to save password in encrypted form


    @Override
    public User saveUser(User user) {
        user.setRole("ROLE_USER"); // Set default role for the user
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User newUser = userRepo.save(user);
        return newUser;
    }

    @Override
    public boolean existEmailCheck(String email) {
        return userRepo.existsByEmail(email);
    }

    public void removeSessionMessage(){
        // This method can be used to remove session messages if needed
        // Implementation can be added based on the session management strategy
        // For example, you can clear the session or remove specific attributes
        // session.removeAttribute("message");
        // or session.invalidate();
        HttpSession session = ((ServletRequestAttributes) (RequestContextHolder.getRequestAttributes())).getRequest().getSession();
        session.removeAttribute("msg");
    }
}
