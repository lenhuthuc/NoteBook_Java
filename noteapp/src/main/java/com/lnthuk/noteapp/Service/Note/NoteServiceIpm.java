package com.lnthuk.noteapp.Service.Note;
import com.lnthuk.noteapp.entity.Note;
import com.lnthuk.noteapp.reposity.NoteReposity;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service

public class NoteServiceIpm implements NoteService {
    @Autowired
    NoteReposity noteReposity;

    @Override
    public List<Note> GetAllNote() {
        return noteReposity.findAll();
    }

    @Override
    public Note getNotebyID(UUID id) {
        return noteReposity.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
    }

    @Override
    public Note createNote(Note note) {
        return noteReposity.save(note);
    }

    @Override
    public void DeleteNote(UUID id) {
        Note note = noteReposity.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
        noteReposity.delete(note);
    }

    @Override
    public Note updateNote(UUID id, String content) {
        Note note = noteReposity.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
        note.setContent(content);
        return noteReposity.save(note);
    }

    @Override
    public List<Note> searchNote(String content) {
        return noteReposity.findByContentContaining(content);
    }
    
}
