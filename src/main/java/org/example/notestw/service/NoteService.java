package org.example.notestw.service;

import org.example.notestw.dto.NoteRequestDto;
import org.example.notestw.dto.NoteResponseDto;
import org.example.notestw.exception.NoteNotFoundException;
import org.example.notestw.mapper.NoteMapper;
import org.example.notestw.model.NoteEntity;
import org.example.notestw.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteService {
    private final NoteRepository noteRepository;
    private final NoteMapper noteMapper;

    public NoteService(NoteRepository noteRepository, NoteMapper noteMapper) {
        this.noteRepository = noteRepository;
        this.noteMapper = noteMapper;
    }

    public NoteResponseDto createNote(NoteRequestDto request) {
        validateTitle(request.getTitle());

        NoteEntity note = noteMapper.toEntity(request);
        NoteEntity savedNote = noteRepository.save(note);
        return noteMapper.toDto(savedNote);
    }

    public NoteResponseDto getNoteById(Long id) {
        NoteEntity note = getNoteEntityById(id);
        return noteMapper.toDto(note);
    }

    public List<NoteResponseDto> getAllNotes(String tag) {
        List<NoteEntity> allNotes = noteRepository.findAll();

        if (tag != null && !tag.trim().isEmpty()) {
            allNotes = allNotes.stream()
                    .filter(note -> note.getTags().contains(tag))
                    .toList();
        }

        return allNotes.stream()
                .map(noteMapper::toDto)
                .collect(Collectors.toList());
    }

    public NoteResponseDto updateNote(Long id, NoteRequestDto request) {
        validateTitle(request.getTitle());

        NoteEntity existingNote = getNoteEntityById(id);
        existingNote.setTitle(request.getTitle());
        existingNote.setContent(request.getContent());
        if (request.getTags() != null) {
            existingNote.setTags(request.getTags());
        }

        NoteEntity updatedNote = noteRepository.save(existingNote);
        return noteMapper.toDto(updatedNote);
    }


    public void deleteNote(Long id) {
        if (!noteRepository.deleteById(id)) {
            throw new NoteNotFoundException("Note with id " + id + " not found");
        }
    }


    private void validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
    }

    private NoteEntity getNoteEntityById(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("Note with id " + id + " not found"));
    }
}
