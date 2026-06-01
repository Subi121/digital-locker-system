// package com.examly.springapp.model;

// import javax.persistence.*;
// import java.time.LocalDate;

// @Entity
// @Table(name = "folder2")
// public class Folder {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     @Column(name = "fol_id")
//     private Long fol_id;

//     @Column(name = "fol_name")
//     private String fol_name;

//     @Column(name = "owner_id")
//     private Long ownerId;
    

//     @Column(name = "created_at")
//     private LocalDate createdAt;

//     @Column(name = "description")
//     private String description;

//     public Folder() {}

//     public Folder(String fol_name, Long ownerId, LocalDate createdAt, String description) {
//         this.fol_name = fol_name;
//         this.ownerId = ownerId;
//         this.createdAt = createdAt;
//         this.description = description;
//     }

//     // Getters and Setters
//     public Long getFol_id() { return fol_id; }
//     public void setFol_id(Long fol_id) { this.fol_id = fol_id; }

//     public String getFol_name() { return fol_name; }
//     public void setFol_name(String fol_name) { this.fol_name = fol_name; }

//     public Long getOwnerId() { return ownerId; }
//     public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }

//     public LocalDate getCreatedAt() { return createdAt; }
//     public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

//     public String getDescription() { return description; }
//     public void setDescription(String description) { this.description = description; }
// }

package com.examly.springapp.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class Folder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fol_id")
    private Long fol_id;

    @Column(name = "fol_name", nullable = false)
    private String fol_name;

    // Proper relationship to User (owner of the folder)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", referencedColumnName = "id", nullable = false)
    private User owner;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "description")
    private String description;

    public Folder() {}

    public Folder(String fol_name, User owner, LocalDate createdAt, String description) {
        this.fol_name = fol_name;
        this.owner = owner;
        this.createdAt = createdAt;
        this.description = description;
    }

    // --- Getters and Setters ---
    public Long getFol_id() {
        return fol_id;
    }

    public void setFol_id(Long fol_id) {
        this.fol_id = fol_id;
    }

    public String getFol_name() {
        return fol_name;
    }

    public void setFol_name(String fol_name) {
        this.fol_name = fol_name;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
// package com.examly.springapp.model;

// import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
// import com.fasterxml.jackson.annotation.JsonProperty;

// import javax.persistence.*;
// import java.time.LocalDate;

// @Entity
// @Table(name = "folder3")
// public class Folder {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     @Column(name = "fol_id")
//     private Long fol_id;

//     @Column(name = "fol_name", nullable = false)
//     private String fol_name;

//     // Proper relationship to User (owner of the folder)
//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "owner_id", referencedColumnName = "id", nullable = false)
//     @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
//     private User owner;

//     @Column(name = "created_at")
//     private LocalDate createdAt;

//     @Column(name = "description")
//     private String description;

//     public Folder() {}

//     public Folder(String fol_name, User owner, LocalDate createdAt, String description) {
//         this.fol_name = fol_name;
//         this.owner = owner;
//         this.createdAt = createdAt;
//         this.description = description;
//     }

//     // --- Getters and Setters ---
//     public Long getFol_id() {
//         return fol_id;
//     }

//     public void setFol_id(Long fol_id) {
//         this.fol_id = fol_id;
//     }

//     public String getFol_name() {
//         return fol_name;
//     }

//     public void setFol_name(String fol_name) {
//         this.fol_name = fol_name;
//     }

//     public User getOwner() {
//         return owner;
//     }

//     public void setOwner(User owner) {
//         this.owner = owner;
//     }

//     public LocalDate getCreatedAt() {
//         return createdAt;
//     }

//     public void setCreatedAt(LocalDate createdAt) {
//         this.createdAt = createdAt;
//     }

//     public String getDescription() {
//         return description;
//     }

//     public void setDescription(String description) {
//         this.description = description;
//     }

//     // ✅ For POST: accept only ownerId
//     @JsonProperty("ownerId")
//     public void setOwnerId(Long ownerId) {
//         User user = new User();
//         user.setId(ownerId);
//         this.owner = user;
//     }

//     // ✅ For GET: return only ownerId (extra field)
//     @JsonProperty("ownerId")
//     public Long getOwnerId() {
//         return this.owner != null ? this.owner.getId() : null;
//     }
// }
