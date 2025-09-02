// /*package com.examly.springapp.controller;

// public class DocumentController {
    
// }*/
// package com.examly.springapp.controller;

// import com.examly.springapp.model.Document;
// import com.examly.springapp.service.DocumentService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import java.util.*;

// @RestController
// @RequestMapping("/documents")
// @CrossOrigin(origins = "*")
// public class DocumentController {

//     @Autowired
//     private DocumentService documentService;

//     // ✅ Upload document using raw bytes instead of MultipartFile
//     @PostMapping("/upload")
//     public ResponseEntity<String> uploadDocument(
//             @RequestParam String filename,
//             @RequestParam String email,
//             @RequestBody byte[] fileData) {

//         documentService.saveDocument(filename, email, fileData);
//         return ResponseEntity.ok("Document uploaded successfully!");
//     }

//     // ✅ Get metadata list
//     @GetMapping("/metadata")
//     public List<Map<String, Object>> getAllMetadata() {
//         return documentService.getAllMetadata();
//     }

//     // ✅ Download document by ID
//     @GetMapping("/download/{id}")
//     public ResponseEntity<byte[]> downloadDocument(@PathVariable Long id) {
//         Optional<Document> documentOptional = documentService.getDocument(id);

//         if (documentOptional.isPresent()) {
//             Document document = documentOptional.get();
//             return ResponseEntity.ok()
//                     .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + document.getFilename())
//                     .contentType(MediaType.APPLICATION_OCTET_STREAM)
//                     .body(document.getFileData());
//         } else {
//             return ResponseEntity.notFound().build();
//         }
//     }
// }
package com.examly.springapp.controller;

import com.examly.springapp.model.Document;
import com.examly.springapp.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/documents")
@CrossOrigin(origins = "*")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    // ✅ Upload document using MultipartFile (easier in Swagger)
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam String email) throws IOException {

        documentService.saveDocument(file.getOriginalFilename(), email, file.getBytes());
        return ResponseEntity.ok("Document uploaded successfully!");
    }

    // ✅ Get metadata list
    @GetMapping("/metadata")
    public List<Map<String, Object>> getAllMetadata() {
        return documentService.getAllMetadata();
    }

    // ✅ Download document by ID
    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadDocument(@PathVariable Long id) {
        Optional<Document> documentOptional = documentService.getDocument(id);

        if (documentOptional.isPresent()) {
            Document document = documentOptional.get();

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + document.getFilename() + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(document.getFileData());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}