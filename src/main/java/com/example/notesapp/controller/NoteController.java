package com.example.notesapp.controller;

import com.example.notesapp.entity.Note;
import com.example.notesapp.entity.User;
import com.example.notesapp.repository.UserRepository;
import com.example.notesapp.service.NoteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {
    @Autowired
    private NoteService noteService;

    @Autowired
    private UserRepository userRepository;

   
    @GetMapping
    public List<Note> getNotes() {
         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUsername(authentication.getName()).orElseThrow();
        return noteService.getNotes(user);
    }

    @PostMapping
    public Note create(@RequestBody Note note) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUsername(authentication.getName()).orElseThrow();
        return noteService.create(note, user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Authentication auth) {
        User user = userRepository.findByUsername(auth.getName()).orElseThrow();
        noteService.delete(id, user);
    }
}
