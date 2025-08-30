/*package com.examly.springapp.service;

public class DocumentService {
    
}*/
package com.examly.springapp.service;

import com.examly.springapp.model.Document;
import com.examly.springapp.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    // ✅ Save document directly using filename, email, and bytes
    public Document saveDocument(String filename, String email, byte[] fileData) {
        Document document = new Document();
        document.setFilename(filename);
        document.setEmail(email);
        document.setFileData(fileData);
        return documentRepository.save(document);
    }

    // ✅ Get single document by ID
    public Optional<Document> getDocument(Long id) {
        return documentRepository.findById(id);
    }

    // ✅ Get metadata only (id, filename, email) without fileData
    public List<Map<String, Object>> getAllMetadata() {
        List<Document> documents = documentRepository.findAll();
        List<Map<String, Object>> metadataList = new ArrayList<>();

        for (Document doc : documents) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", doc.getId());
            map.put("filename", doc.getFilename());
            map.put("email", doc.getEmail());
            metadataList.add(map);
        }
        return metadataList;
    }
}
