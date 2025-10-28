package com.lnthuk.noteapp.reposity;
import com.lnthuk.noteapp.entity.Note;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NoteReposity extends JpaRepository<Note,UUID> {
    List <Note> findByContentContaining(String content);
}