
// package com.examly.springapp.dto;

// public class DocumentDTO {
//     private Long doc_id;
//     private String doc_name;
//     private Long userId;     // uploader
//     private Long folderId;   // parent folder

//     public DocumentDTO() {}

//     public DocumentDTO(Long doc_id, String doc_name, Long userId, Long folderId) {
//         this.doc_id = doc_id;
//         this.doc_name = doc_name;
//         this.userId = userId;
//         this.folderId = folderId;
//     }

//     // Getters & Setters
//     public Long getDoc_id() { return doc_id; }
//     public void setDoc_id(Long doc_id) { this.doc_id = doc_id; }

//     public String getDoc_name() { return doc_name; }
//     public void setDoc_name(String doc_name) { this.doc_name = doc_name; }

//     public Long getUserId() { return userId; }
//     public void setUserId(Long userId) { this.userId = userId; }

//     public Long getFolderId() { return folderId; }
//     public void setFolderId(Long folderId) { this.folderId = folderId; }
// }
package com.examly.springapp.dto;

public class DocumentDTO {
    private Long doc_id;
    private String doc_name;
    private Long userId;     // uploader
    private Long folderId;   // parent folder
    private byte[] fileData; // <-- add this to store file content

    public DocumentDTO() {}

    public DocumentDTO(Long doc_id, String doc_name, Long userId, Long folderId, byte[] fileData) {
        this.doc_id = doc_id;
        this.doc_name = doc_name;
        this.userId = userId;
        this.folderId = folderId;
        this.fileData = fileData;
    }

    // Getters & Setters
    public Long getDoc_id() { return doc_id; }
    public void setDoc_id(Long doc_id) { this.doc_id = doc_id; }

    public String getDoc_name() { return doc_name; }
    public void setDoc_name(String doc_name) { this.doc_name = doc_name; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getFolderId() { return folderId; }
    public void setFolderId(Long folderId) { this.folderId = folderId; }

    public byte[] getFileData() { return fileData; }
    public void setFileData(byte[] fileData) { this.fileData = fileData; }
}