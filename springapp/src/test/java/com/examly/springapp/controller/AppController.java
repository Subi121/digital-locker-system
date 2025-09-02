// // package com.examly.springapp.controller;

// // public class AppController {
    
// // }
// package com.examly.springapp.controller;

// import com.examly.springapp.model.User;
// import com.examly.springapp.model.Folder;
// import com.examly.springapp.model.ActivityLog;
// import com.examly.springapp.service.AppService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api")
// @CrossOrigin(origins = "*")
// public class AppController {

//     @Autowired
//     private AppService appSer;

//     /* ---------------- USER APIS ---------------- */

//     @GetMapping("/users")
//     public List<User> getAllUsers() {
//         return appSer.getAllUsers();
//     }

//     @GetMapping("/users/{id}")
//     public User getUser(@PathVariable Long id) {
//         return appSer.getUserById(id);
//     }

//     @PostMapping("/users")
//     public User createUser(@RequestBody User user) {
//         return appSer.saveUser(user);
//     }

//     @PutMapping("/users/{id}")
//     public User updateUser(@PathVariable Long id, @RequestBody User user) {
//         return appSer.updateUser(id, user);
//     }

//     @DeleteMapping("/users/{id}")
//     public String deleteUser(@PathVariable Long id) {
//         appSer.deleteUser(id);
//         return "User deleted successfully!";
//     }

//     /* ---------------- FOLDER APIS ---------------- */

//     @GetMapping("/folders")
//     public List<Folder> getAllFolders() {
//         return appSer.getAllFolders();
//     }

//     @GetMapping("/folders/{id}")
//     public Folder getFolder(@PathVariable Long id) {
//         return appSer.getFolderById(id);
//     }

//     @PostMapping("/folders")
//     public Folder createFolder(@RequestBody Folder folder) {
//         return appSer.saveFolder(folder);
//     }

//     @PutMapping("/folders/{id}")
//     public Folder updateFolder(@PathVariable Long id, @RequestBody Folder folder) {
//         return appSer.updateFolder(id, folder);
//     }

//     @DeleteMapping("/folders/{id}")
//     public String deleteFolder(@PathVariable Long id) {
//         appSer.deleteFolder(id);
//         return "Folder deleted successfully!";
//     }

//     /* ---------------- ACTIVITY LOG APIS ---------------- */

//     @GetMapping("/logs")
//     public List<ActivityLog> getAllLogs() {
//         return appSer.getAllLogs();
//     }

//     @GetMapping("/logs/{id}")
//     public ActivityLog getLog(@PathVariable Long id) {
//         return appSer.getLogById(id);
//     }

//     @PostMapping("/logs")
//     public ActivityLog createLog(@RequestBody ActivityLog log) {
//         return appSer.saveLog(log);
//     }

//     @DeleteMapping("/logs/{id}")
//     public String deleteLog(@PathVariable Long id) {
//         appSer.deleteLog(id);
//         return "Log deleted successfully!";
//     }
// }
package com.examly.springapp.controller;

import com.examly.springapp.model.*;
import com.examly.springapp.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AppController {

    @Autowired
    private AppService appService;

    /*---------------------------------- USER API ----------------------------------*/

    // Get all users
    @GetMapping("/usersFetch")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(appService.getAllUsers());
    }

    // Create new user
    @PostMapping("/usersCreate")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.ok(appService.saveUser(user));
    }

    // Update user by ID
    @PutMapping("/usersUpdate/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(appService.updateUser(id, user));
    }

    // Delete user by ID
    @DeleteMapping("/usersDelete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        appService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully!");
    }

    /*---------------------------------- FOLDER API ----------------------------------*/

    // Get all folders
    @GetMapping("/foldersFetch")
    public ResponseEntity<List<Folder>> getAllFolders() {
        return ResponseEntity.ok(appService.getAllFolders());
    }

    // Create new folder
    @PostMapping("/foldersCreate")
    public ResponseEntity<Folder> createFolder(@RequestBody Folder folder) {
        return ResponseEntity.ok(appService.saveFolder(folder));
    }

    // Update folder by ID
    @PutMapping("/foldersUpdate/{id}")
    public ResponseEntity<Folder> updateFolder(@PathVariable Long id, @RequestBody Folder folder) {
        return ResponseEntity.ok(appService.updateFolder(id, folder));
    }

    // Delete folder by ID
    @DeleteMapping("/foldersDelete/{id}")
    public ResponseEntity<String> deleteFolder(@PathVariable Long id) {
        appService.deleteFolder(id);
        return ResponseEntity.ok("Folder deleted successfully!");
    }

    /*---------------------------------- ACTIVITY LOG API ----------------------------------*/

    // Get all activity logs
    @GetMapping("/activity-logsFetch")
    public ResponseEntity<List<ActivityLog>> getAllLogs() {
        return ResponseEntity.ok(appService.getAllLogs());
    }

    // Create new activity log
    @PostMapping("/activity-logsCreate")
    public ResponseEntity<ActivityLog> createLog(@RequestBody ActivityLog log) {
        return ResponseEntity.ok(appService.saveLog(log));
    }

    // Delete activity log by ID
    @DeleteMapping("/activity-logsDelete/{id}")
    public ResponseEntity<String> deleteLog(@PathVariable Long id) {
        appService.deleteLog(id);
        return ResponseEntity.ok("Activity log deleted successfully!");
    }
}
