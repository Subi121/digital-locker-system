// package com.examly.springapp.service;

// import com.examly.springapp.dto.DocumentDTO;
// import com.examly.springapp.model.Document;
// import com.examly.springapp.model.Folder;
// import com.examly.springapp.model.User;
// import com.examly.springapp.repository.DocumentRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;
// import java.util.Optional;
// import java.util.stream.Collectors;

// import javax.transaction.Transactional;

// @Service
// public class DocumentService {

//     @Autowired
//     public DocumentRepository documentRepository;

//     // Convert Entity -> DTO
//     private DocumentDTO mapToDTO(Document doc) {
//         return new DocumentDTO(
//                 doc.getDoc_id(),
//                 doc.getDoc_name(),
//                 doc.getUser() != null ? doc.getUser().getId() : null,
//                 doc.getFolder() != null ? doc.getFolder().getFol_id() : null
//         );
//     }
 
//     // Save document
//     public DocumentDTO saveDocument(String name, byte[] fileData, User user, Folder folder) {
//         Document doc = new Document();
//         doc.setDoc_name(name);
//         doc.setFileData(fileData);
//         doc.setUser(user);        // corrected
//         doc.setFolder(folder);

//         Document saved = documentRepository.save(doc);
//         return mapToDTO(saved);
//     }
//     public Optional<DocumentDTO> getDocumentById(Long id) {
//     return documentRepository.findById(id)
//             .map(document -> new DocumentDTO(
//                     document.getDoc_id(),
//                     document.getDoc_name(),
//                     document.getUser() != null ? document.getUser().getId() : null,     // extract user ID
//                     document.getFolder() != null ? document.getFolder().getFol_id() : null  // extract folder ID
//             ));
// }


//     // Get all documents
//     public List<DocumentDTO> getAllDocuments() {
//         return documentRepository.findAll()
//                 .stream()
//                 .map(this::mapToDTO)
//                 .collect(Collectors.toList());
//     }

//     // Get document by ID
//     public Optional<DocumentDTO> getDocument(Long id) {
//         return documentRepository.findById(id).map(this::mapToDTO);
//     }
//     //  @Transactional
//     // public boolean deleteDocument(Long id) {
//     //     if (documentRepository.existsById(id)) {
//     //         documentRepository.deleteById(id);
//     //         return true;
//     //     }
//     //     return false;

//     // }
// //     @Transactional
// // public boolean deleteDocument(Long id) {
// //     return documentRepository.findById(id).map(doc -> {
// //         // break relationships to avoid foreign key constraint errors
// //         doc.setUser(null);
// //         doc.setFolder(null);
// //         documentRepository.delete(doc);
// //         return true;
// //     }).orElse(false);
// // }
// @Transactional
// public boolean deleteDocument(Long id) {
//     return documentRepository.findById(id).map(doc -> {
//         // Break relations before deleting
//         doc.setUser(null);
//         doc.setFolder(null);
//         documentRepository.save(doc);
//         documentRepository.delete(doc);
//         return true;
//     }).orElse(false);
// }


// }


package com.examly.springapp.service;

import com.examly.springapp.dto.DocumentDTO;
import com.examly.springapp.model.Document;
import com.examly.springapp.model.Folder;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.DocumentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepo;

    // Convert Entity -> DTO
    private DocumentDTO mapToDTO(Document doc) {
        return new DocumentDTO(
                doc.getDoc_id(),
                doc.getDoc_name(),
                doc.getUser().getId(),
               
                doc.getFolder().getFol_id(),  // ✅ correct
                doc.getFileData()
        );
    }

    // Save document
    public DocumentDTO saveDocument(String docName, byte[] fileData, User user, Folder folder) {
        Document doc = new Document();
        doc.setDoc_name(docName);
        doc.setFileData(fileData);
        doc.setUser(user);
        doc.setFolder(folder);

        Document saved = documentRepo.save(doc);
        return mapToDTO(saved);
    }

    // Get all documents
    public List<DocumentDTO> getAllDocuments() {
        return documentRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Get document by ID
    public Optional<DocumentDTO> getDocumentById(Long id) {
        return documentRepo.findById(id).map(this::mapToDTO);
    }

    // Delete document
    public boolean deleteDocument(Long id) {
        if (documentRepo.existsById(id)) {
            documentRepo.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}