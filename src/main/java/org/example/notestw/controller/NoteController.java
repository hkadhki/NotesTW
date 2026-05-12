package org.example.notestw.controller;

import org.example.notestw.dto.NoteRequestDto;
import org.example.notestw.dto.NoteResponseDto;
import org.example.notestw.model.NoteEntity;
import org.example.notestw.service.NoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {
    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteResponseDto createNote(@RequestBody NoteRequestDto request) {
        return noteService.createNote(request);
    }


    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public NoteResponseDto getNote(@PathVariable Long id) {
        return noteService.getNoteById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<NoteResponseDto> getNotes(@RequestParam(required = false) String tag) {
        return noteService.getAllNotes(tag);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public NoteResponseDto updateNote(@PathVariable Long id, @RequestBody NoteRequestDto request) {
        return noteService.updateNote(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
    }
}
