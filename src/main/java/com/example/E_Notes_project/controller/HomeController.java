package com.example.E_Notes_project.controller;

//This is spring MVC controller for handling user requests in the E-Notes project.
// It provides endpoints for user registration, login, and note management.
// It uses Spring's @Controller annotation to define a controller class and maps HTTP requests to methods using @GetMapping and @PostMapping annotations.
//This written code is not REST API controller, it is a traditional MVC controller.
//Because here use @Controller annotation instead of @RestController.
//@Controller annotation return view names lke "index", "register", etc.,
//which are resolved by a view resolver to render HTML pages.


import com.example.E_Notes_project.entity.User;
import com.example.E_Notes_project.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;
    //UserService is an interface that does not contain any object here we use object of UserServiceImpl class.
    //Autowired annotation is used to inject the UserService dependency into the HomeController.
    //This allows the controller to access the methods defined in the UserService interface,
    //which is responsible for user-related operations like saving a user and checking if an email already
    //exists in the database.
    //Here UserService is used to handle user-related operations like save user and email existence check.

    @GetMapping("/")
    public String index(){
        return "index";
    }

    @GetMapping("/register")
    public String register(){
        return "register";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute User user, HttpSession session) {
        boolean f = userService.existEmailCheck(user.getEmail());
        //This method checks if the email already exists in the database.
        //HttpSession is representing the session between the client and server.
        //It is used to store attributes that can be accessed across multiple requests.
        if(f) {
            //If the email already exists, it sets an error message in the session and redirects to the registration page.
            session.setAttribute("msg", "Email already exists! Please try with a different email.");
        }
            //session.setAttribute is used to store the message in the session,
            //which can be accessed in the view to display the error message.
            //This message can be displayed to the user on the registration page.
        else {
            User saveUser = userService.saveUser(user);
            //If the email does not exist, it saves the user using the UserService's save
            if (saveUser != null) {
                session.setAttribute("msg", "Registration successful! You can now log in.");
            } else {
                session.setAttribute("msg", "Registration failed! Please try again.");
            }
        }
            return "redirect:/register";
        //User saveUser = UserService.saveUser(user);
        //This method is called when the user submits the registration form.
        //It takes a User object as input, which is automatically populated with the form data using
    }

    //@ModelAttribute is used to bind the form data to the User object.
    //It automatically maps the form fields to the corresponding properties of the User object.
    //The HttpSession parameter is used to store session attributes, if needed.


    @GetMapping("/signin")
    public String login(){
        return "login";
    }

    @GetMapping("/addNotes")
    public String add_notes(){
        return "add_notes";
    }

    @GetMapping("/viewNotes")
    public String view_notes(){
        return "view_notes";
    }

    @GetMapping("/editNotes")
    public String edit_notes(){
        return "edit_notes";
    }
}
