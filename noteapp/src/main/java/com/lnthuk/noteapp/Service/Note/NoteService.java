package com.lnthuk.noteapp.Service.Note;
import com.lnthuk.noteapp.entity.Note;
import java.util.List;
import java.util.UUID;

public interface NoteService {
    List <Note> GetAllNote();
    Note getNotebyID(UUID id);
    Note createNote(Note note);
    void DeleteNote(UUID id);
    Note updateNote(UUID id, String content);
    List <Note> searchNote(String content);
}
