package org.example.notestw.repository;

import org.example.notestw.model.NoteEntity;

import java.util.List;
import java.util.Optional;

public interface NoteRepository {
    NoteEntity save(NoteEntity note);
    Optional<NoteEntity> findById(Long id);
    List<NoteEntity> findAll();
    boolean deleteById(Long id);
}
