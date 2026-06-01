// package com.examly.springapp.controller;

// import com.examly.springapp.dto.DocumentDTO;
// import com.examly.springapp.model.User;
// import com.examly.springapp.model.Folder;
// import com.examly.springapp.service.DocumentService;
// import com.examly.springapp.service.UserService;
// import com.examly.springapp.service.FolderService;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.IOException;
// import java.util.List;
// import java.util.Optional;

// @RestController
// @RequestMapping("/documents")
// @CrossOrigin(origins = "*")
// public class DocumentController {

//     @Autowired
//     private DocumentService documentService;

//     @Autowired
//     private UserService userService;

//     @Autowired
//     private FolderService folderService;

//     // Upload document
//     @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//     public ResponseEntity<DocumentDTO> uploadDocument(
//             @RequestParam("file") MultipartFile file,
//             @RequestParam("userId") Long userId,
//             @RequestParam("folderId") Long folderId) throws IOException {

//         User user = userService.getUserEntityById(userId);
//         Folder folder = folderService.getFolderEntityById(folderId);

//         DocumentDTO savedDoc = documentService.saveDocument(
//                 file.getOriginalFilename(),
//                 file.getBytes(),
//                 user,
//                 folder
//         );

//         return ResponseEntity.ok(savedDoc);
//     } 
//     // DocumentController.java
// @GetMapping("getById/{id}")
// public ResponseEntity<DocumentDTO> getDocumentById(@PathVariable Long id) {
//     Optional<DocumentDTO> document = documentService.getDocumentById(id);
//     return document.map(ResponseEntity::ok)
//                    .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
// }


//     // Get all documents
//     @GetMapping
//     public List<DocumentDTO> getAllDocuments() {
//         return documentService.getAllDocuments();
//     }

//     // Download document
//     @GetMapping("/download/{id}")
//     public ResponseEntity<byte[]> downloadDocument(@PathVariable Long id) {
//         return documentService.documentRepository.findById(id)
//                 .map(document -> ResponseEntity.ok()
//                         .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + document.getDoc_name() + "\"")
//                         .contentType(MediaType.APPLICATION_OCTET_STREAM)
//                         .body(document.getFileData())
//                 ).orElse(ResponseEntity.notFound().build());
//     }

//     @DeleteMapping("delete/{id}")
// public ResponseEntity<String> deleteDocument(@PathVariable Long id) {
//     boolean deleted = documentService.deleteDocument(id);

//     if (deleted) {
//         return ResponseEntity.ok("Document deleted successfully.");
//     } else {
//         return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                              .body("Document not found with ID: " + id);
//     }
// }
// }


package com.examly.springapp.controller;

import com.examly.springapp.dto.DocumentDTO;
import com.examly.springapp.model.Folder;
import com.examly.springapp.model.User;
import com.examly.springapp.service.DocumentService;
import com.examly.springapp.service.FolderService;
import com.examly.springapp.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/documents")
@CrossOrigin(origins = "*")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private UserService userService;

    @Autowired
    private FolderService folderService;

    // ------------------ Upload Document ------------------
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam("userId") Long userId,
            @RequestParam("folderId") Long folderId) {

        try {
            User user = userService.getUserEntityById(userId);
            // User user = userService.getUserById(userId);
            Folder folder = folderService.getFolderEntityById(folderId);

            DocumentDTO savedDoc = documentService.saveDocument(
                    file.getOriginalFilename(),
                    file.getBytes(),
                    user,
                    folder
            );

            return ResponseEntity.ok(savedDoc);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("File upload failed: " + e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // ------------------ Get Document by ID ------------------
    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getDocumentById(@PathVariable Long id) {
        Optional<DocumentDTO> document = documentService.getDocumentById(id);

        if (document.isPresent()) {
            return ResponseEntity.ok(document.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Document not found with ID: " + id);
        }
    }

    // ------------------ Get All Documents ------------------
    @GetMapping
    public ResponseEntity<List<DocumentDTO>> getAllDocuments() {
        List<DocumentDTO> documents = documentService.getAllDocuments();
        return ResponseEntity.ok(documents);
    }

    // ------------------ Download Document ------------------
    @GetMapping("/download/{id}")
    public ResponseEntity<?> downloadDocument(@PathVariable Long id) {
        Optional<DocumentDTO> docDTO = documentService.getDocumentById(id);

        if (docDTO.isPresent()) {
            DocumentDTO document = docDTO.get();
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + document.getDoc_name() + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(document.getFileData());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Document not found with ID: " + id);
        }
    }

    // ------------------ Delete Document ------------------
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteDocument(@PathVariable Long id) {
        try {
            boolean deleted = documentService.deleteDocument(id);
            if (deleted) {
                return ResponseEntity.ok("Document deleted successfully.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Document not found with ID: " + id);
            }
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting document: " + e.getMessage());
        }
    }
}