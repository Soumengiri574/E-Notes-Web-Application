package com.example.E_Notes_project.repository;

import com.example.E_Notes_project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {

    //here only define methods no need to define body of methods
    public boolean existsByEmail(String email);
    // Method to check if an email already exists in the database




    public User findByEmail(String email);

}





//Repository layer is responsible for data access and manipulation.
// It interacts with the database to perform CRUD operations on the User entity.
// In this case, it extends JpaRepository, which provides built-in methods for common database operations
// like saving, finding, deleting, and checking existence of entities.