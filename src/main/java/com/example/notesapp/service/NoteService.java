package com.example.notesapp.service;

import com.example.notesapp.entity.Note;
import com.example.notesapp.entity.User;
import com.example.notesapp.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {
    private final NoteRepository noteRepository;

    public NoteService(NoteRepository repo) {
        this.noteRepository = repo;
    }

    public List<Note> getNotes(User user) {
        return noteRepository.findByUser(user);
    }

    public Note create(Note note, User user) {
        note.setUser(user);
        return noteRepository.save(note);
    }

    public void delete(Long id, User user) {
        Note note = noteRepository.findById(id).orElseThrow();
        if (!note.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        noteRepository.delete(note);
    }
}
