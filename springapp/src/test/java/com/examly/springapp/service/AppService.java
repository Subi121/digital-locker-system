// package com.examly.springapp.service;

// public class AppService {
    
// }
package com.examly.springapp.service;

import com.examly.springapp.model.*;
import com.examly.springapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppService {

    @Autowired private UserRepo userRepo;
    @Autowired private DocumentRepository documentRepo;
    @Autowired private FolderRepo folderRepo;
    @Autowired private ActivityLogRepo activityLogRepo;

    // Users CRUD
    public List<User> getAllUsers() { return userRepo.findAll(); }
    public User saveUser(User user) { return userRepo.save(user); }
    public User updateUser(Long id, User user) { user.setId(id); return userRepo.save(user); }
    public void deleteUser(Long id) { userRepo.deleteById(id); }

    // // Documents CRUD
    // public List<Document> getAllDocuments() { return documentRepo.findAll(); }
    // public Document saveDocument(Document document) { return documentRepo.save(document); }
    // public Document updateDocument(Long id, Document document) { document.setId(id); return documentRepo.save(document); }
    // public void deleteDocument(Long id) { documentRepo.deleteById(id); }

    // Folders CRUD operation
    public List<Folder> getAllFolders() { return folderRepo.findAll(); }
    public Folder saveFolder(Folder folder) { return folderRepo.save(folder); }
    public Folder updateFolder(Long id, Folder folder) { folder.setId(id); return folderRepo.save(folder); }
    public void deleteFolder(Long id) { folderRepo.deleteById(id); }

    // Activity Logs CRUD
    public List<ActivityLog> getAllLogs() { return activityLogRepo.findAll(); }
    public ActivityLog saveLog(ActivityLog log) { return activityLogRepo.save(log); }
    public void deleteLog(Long id) { activityLogRepo.deleteById(id); }
}
