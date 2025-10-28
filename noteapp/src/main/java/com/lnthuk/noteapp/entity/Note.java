package com.lnthuk.noteapp.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "notes")

@AllArgsConstructor
@Setter
@Getter

public class Note {
    @Id
    @GeneratedValue
    private UUID id;
    private String content;
    private String title;
    private String createdAt;
    private String updatedAt;
    @ManyToOne  
    @JoinColumn(name = "user_id", referencedColumnName = "id")  
    private User user;
    public Note() {}
    public Note(String content) {
        this.content = content;
    }
    public String getContent() {return content;}
    public UUID getId() {return id;}
    public void setContent(String content) {
        this.content = content;
    }
}
