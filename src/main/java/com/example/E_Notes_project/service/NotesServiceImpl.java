package com.example.E_Notes_project.service;

import com.example.E_Notes_project.entity.Notes;
import com.example.E_Notes_project.entity.User;
import com.example.E_Notes_project.repository.NotesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotesServiceImpl implements NotesService {

    @Autowired
    private NotesRepository notesRepository;

    @Override
    public Notes saveNotes(Notes notes) {
        return notesRepository.save(notes);
    }

    @Override
    public Notes getNotesById(int id) {
        return notesRepository.findById(id).get();
    }

    @Override
    public Page<Notes> getNotesByUser(User user, int pageNo) {
       Pageable pageable= PageRequest.of(pageNo,5); // This line is not used in the repository method, so it can be removed
        return notesRepository.findByUser(user,pageable); // PageRequest.of(pageNo, 5) is not used here, as it is not implemented in the repository
    }

//    @Override
//    public List<Notes> getNotesByUser(User user) {
//        return notesRepository.findByUser(user);
//    }

    @Override
    public Notes updateNotes(Notes notes) {
        return notesRepository.save(notes);
    }

    @Override
    public boolean deleteNotes(int id) {
        Notes notes =  notesRepository.findById(id).get();
        if (notes != null) {
            notesRepository.delete(notes);
            return true;
        }
        return false;
    }
}
