// package com.examly.springapp.repository;

// public class UserRepo {
    
// }
package com.examly.springapp.repository;

import com.examly.springapp.model.Document;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Folder;
import com.examly.springapp.model.User;
@Repository
public interface UserRepo extends JpaRepository<User, Long> {

}