// package com.examly.springapp.repository;

// public class ActivityLogRepo {
    
// }
package com.examly.springapp.repository;

//import com.examly.springapp.model.Document;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.ActivityLog;

//import com.examly.springapp.model.Folder;
//import com.examly.springapp.model.User;
@Repository
public interface ActivityLogRepo extends JpaRepository<ActivityLog, Long> {

}