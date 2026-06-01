// package com.examly.springapp.controller;

// import com.examly.springapp.model.Folder;
// import com.examly.springapp.service.FolderService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.time.LocalDate;
// import java.util.List;

// @RestController
// @RequestMapping("/folders")
// @CrossOrigin(origins = "http://localhost:8081")  // React frontend origin
// public class FolderController {

//     @Autowired
//     private FolderService folderService;

//     // Fetch all folders with pagination
//     @GetMapping("/fetch")
//     public ResponseEntity<List<Folder>> getAllFolders(@RequestParam(defaultValue = "0") int page,
//                                                       @RequestParam(defaultValue = "10") int size) {
//         return ResponseEntity.ok(folderService.getAllFolders(page, size).getContent());
//     }

//     // Create new folder
//     @PostMapping("/create")
//     public ResponseEntity<Folder> createFolder(@RequestBody Folder folder) {
//         folder.setCreatedAt(LocalDate.now()); // backend sets createdAt
//         Folder savedFolder = folderService.saveFolder(folder);
//         return ResponseEntity.ok(savedFolder);
//     }

//     // Update folder by ID
//     @PutMapping("/update/{id}")
//     public ResponseEntity<Folder> updateFolder(@PathVariable Long id, @RequestBody Folder folder) {
//         return ResponseEntity.ok(folderService.updateFolder(id, folder));
//     }

//     // Delete folder by ID
//     @DeleteMapping("/delete/{id}")
//     public ResponseEntity<String> deleteFolder(@PathVariable Long id) {
//         folderService.deleteFolder(id);
//         return ResponseEntity.ok("Folder deleted successfully!");
//     }
// }


package com.examly.springapp.controller;

import com.examly.springapp.dto.FolderDTO;
import com.examly.springapp.service.FolderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/folders")
@CrossOrigin(origins = "http://localhost:3000")  // React frontend origin
public class FolderController {

    @Autowired
    private FolderService folderService;

    // Fetch all folders with pagination
    @GetMapping("/fetch")
    public ResponseEntity<List<FolderDTO>> getAllFolders(@RequestParam(defaultValue = "0") int page,
                                                         @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(folderService.getAllFolders(page, size));
    }

    // Create new folder
    @PostMapping("/create")
    public ResponseEntity<FolderDTO> createFolder(@RequestBody FolderDTO folderDTO) {
        FolderDTO saved = folderService.saveFolder(folderDTO);
        return ResponseEntity.ok(saved);
    }

    // Update folder by ID
    @PutMapping("/update/{id}")
    public ResponseEntity<FolderDTO> updateFolder(@PathVariable Long id, @RequestBody FolderDTO folderDTO) {
        return ResponseEntity.ok(folderService.updateFolder(id, folderDTO));
    }

    // Delete folder by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteFolder(@PathVariable Long id) {
        folderService.deleteFolder(id);
        return ResponseEntity.ok("Folder deleted successfully!");
    }

    // Get folder by ID
    @GetMapping("/{id}")
    public ResponseEntity<Optional<FolderDTO>> getFolderById(@PathVariable Long id) {
        return ResponseEntity.ok(folderService.getFolderById(id));
    }
}
