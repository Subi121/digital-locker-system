
// package com.examly.springapp.model;

// import javax.persistence.*;

// @Entity
// @Table(name = "document1")//documents
// public class Document {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long doc_id;

//     @Column(nullable = false)
//     private String doc_name;

//     @Lob
//     @Column(columnDefinition = "LONGBLOB", nullable = false)
//     private byte[] fileData;

//     // Link to user (who uploaded)
//     @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.PERSIST) // lazy fetch to avoid big joins
//     @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = true)
//     private User user;

//     // Link to folder
//     @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.PERSIST)
//     @JoinColumn(name = "folder_id", referencedColumnName = "fol_id", nullable = true)
//     private Folder folder;

//     // --- Constructors ---
//     public Document() {}

//     public Document(String doc_name, byte[] fileData, User user, Folder folder) {
//         this.doc_name = doc_name;
//         this.fileData = fileData;
//         this.user = user;
//         this.folder = folder;
//     }

//     // --- Getters & Setters ---
//     public Long getDoc_id() {
//         return doc_id;
//     }

//     public void setDoc_id(Long doc_id) {
//         this.doc_id = doc_id;
//     }

//     public String getDoc_name() {
//         return doc_name;
//     }

//     public void setDoc_name(String doc_name) {
//         this.doc_name = doc_name;
//     }

//     public byte[] getFileData() {
//         return fileData;
//     }

//     public void setFileData(byte[] fileData) {
//         this.fileData = fileData;
//     }

//     public User getUser() {
//         return user;
//     }

//     public void setUser(User user) {
//         this.user = user;
//     }

//     public Folder getFolder() {
//         return folder;
//     }

//     public void setFolder(Folder folder) {
//         this.folder = folder;
//     }
// }

package com.examly.springapp.model;

// import javax.persistence.Entity;
// import javax.persistence.Id;
// import javax.persistence.Table;

// import javax.persistence.*;

import javax.persistence.*;
@Entity
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doc_id;

    @Column(nullable = false)
    private String doc_name;

    @Lob // To store file as binary data
    @Column(nullable = false)
    private byte[] fileData;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // uploader

    @ManyToOne
    @JoinColumn(name = "folder_id", nullable = false)
    private Folder folder; // parent folder

    public Document() {}

    public Document(String doc_name, byte[] fileData, User user, Folder folder) {
        this.doc_name = doc_name;
        this.fileData = fileData;
        this.user = user;
        this.folder = folder;
    }

    // Getters & Setters
    public Long getDoc_id() { return doc_id; }
    public void setDoc_id(Long doc_id) { this.doc_id = doc_id; }

    public String getDoc_name() { return doc_name; }
    public void setDoc_name(String doc_name) { this.doc_name = doc_name; }

    public byte[] getFileData() { return fileData; }
    public void setFileData(byte[] fileData) { this.fileData = fileData; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Folder getFolder() { return folder; }
    public void setFolder(Folder folder) { this.folder = folder; }
}