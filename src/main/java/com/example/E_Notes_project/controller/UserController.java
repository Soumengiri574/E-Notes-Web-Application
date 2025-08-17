package com.example.E_Notes_project.controller;

import com.example.E_Notes_project.entity.Notes;
import com.example.E_Notes_project.service.NotesService;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.domain.Page;
import org.springframework.ui.Model;
import com.example.E_Notes_project.entity.User;
import com.example.E_Notes_project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

//import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyles.notes;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private NotesService notesService;

    @ModelAttribute
    public User getUser(Principal p, Model m){
        String email = p.getName();
        User user = userRepo.findByEmail(email);
        m.addAttribute("user", user); // Add the user to the model for use in views
        return user;
    }

    @GetMapping("/addNotes")
    public String addNotes() {
        return "add_Notes"; // This should return the name of the view for adding notes
    }

    @GetMapping("/viewNotes")
    public String viewNotes(Model m, Principal p,@RequestParam(defaultValue = "0") Integer pageNo) {
        User user = getUser(p, m);
        Page<Notes> notes = notesService.getNotesByUser(user,pageNo);
        m.addAttribute("currentPage",pageNo);
        m.addAttribute("totalElements", notes.getTotalElements());
        m.addAttribute("totalPages",notes.getTotalPages());
        m.addAttribute("notesList", notes.getContent()); // Add the list of notes to the model for
        return "view_notes"; // This should return the name of the view for viewing notes
    }

    @GetMapping("/editNotes/{id}")
    public String editNotes(@PathVariable int id,Model m) {
        Notes notes = notesService.getNotesById(id);
        m.addAttribute("n",notes);
        return "edit_notes"; // This should return the name of the view for editing notes
    }


    @PostMapping("/saveNotes")
    public String saveNotes(@ModelAttribute Notes notes, HttpSession session,Principal p , Model m) {
        notes.setDate(LocalDate.now());
        notes.setUser(getUser(p, m));

        Notes saveNotes = notesService.saveNotes(notes);
        if (saveNotes != null) {
            session.setAttribute("msg", "Notes saved successfully!");
        } else {
            session.setAttribute("msg", "Failed to save notes. Please try again.");
        }
        return "redirect:/user/addNotes"; // Redirect to the add notes page after saving
    }



    @PostMapping("/updateNotes")
    public String updateNotes(@ModelAttribute Notes notes, HttpSession session,Principal p , Model m) {
        notes.setDate(LocalDate.now());
        notes.setUser(getUser(p, m));

        Notes saveNotes = notesService.saveNotes(notes);
        if (saveNotes != null) {
            session.setAttribute("msg", "Notes update successfully!");
        } else {
            session.setAttribute("msg", "Failed to update notes. Please try again.");
        }
        return "redirect:/user/viewNotes"; // Redirect to the add notes page after saving
    }




    @GetMapping("/deleteNotes/{id}")
    public String deleteNotes(@PathVariable int id,HttpSession session) {
        boolean f = notesService.deleteNotes(id);
        if(f){
            session.setAttribute("msg", "Notes deleted successfully!");
        }else{
            session.setAttribute("msg", "Failed to delete notes. Please try again.");
        }
        return "redirect:                                                                                     /user/viewNotes"; // This should return the name of the view for editing notes
    }

}
