package com.example.E_Notes_project.repository;

import com.example.E_Notes_project.entity.Notes;
import com.example.E_Notes_project.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotesRepository extends JpaRepository<Notes,Integer> {

    public Page<Notes> findByUser(User user, Pageable pageable);
}
