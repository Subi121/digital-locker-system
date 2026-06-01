
// package com.examly.springapp.model;

// import javax.persistence.*;
// import java.time.LocalDateTime;

// @Entity
// @Table(name = "activity_logs")
// public class ActivityLog {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long act_id;
// private Long userId;
//      private Long documentId;
//     private String action;
//     private LocalDateTime timestamp;
    

//     public ActivityLog() {}

//     public ActivityLog(Long act_id,  Long documentId,String action,LocalDateTime timestamp) {
//         this.act_id= act_id;
//              this.documentId = documentId;
//         this.action = action;
//         this.timestamp = timestamp;
        
 
//     }

//     // Getters & Setters
//     public Long getAct_id() { return act_id; }
//     public void setAct_id(Long act_id) { this.act_id = act_id; }
//     public String getAction() { return action; }
//     public void setAction(String action) { this.action = action; }
//     public LocalDateTime getTimestamp() { return timestamp; }
//     public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
//     public Long getUserId() { return userId; }
//     public void setUserId(Long userId) { this.userId = userId; }
//     public Long getDocumentId() { return documentId; }
//     public void setDocumentId(Long documentId) { this.documentId = documentId; }
// }
package com.examly.springapp.model;

import javax.persistence.*;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity

public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long act_id;

    @Column(nullable = false)
    private String action;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    // Many logs belong to one Document
    @ManyToOne
    @JoinColumn(name = "document_id", nullable = false)
    private Document document;

    // Many logs belong to one User
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Getters & Setters
    public Long getAct_id() { return act_id; }
    public void setAct_id(Long act_id) { this.act_id = act_id; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public Document getDocument() { return document; }
    public void setDocument(Document document) { this.document = document; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
