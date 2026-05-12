package org.example.notestw.repository;

import org.example.notestw.model.NoteEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class HashMapNoteRepository implements NoteRepository {
    private final ConcurrentMap<Long, NoteEntity> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public NoteEntity save(NoteEntity note) {
        if (note.getId() == null) {
            note.setId(idGenerator.incrementAndGet());
        }

        store.put(note.getId(), note);
        return note;
    }

    @Override
    public Optional<NoteEntity> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<NoteEntity> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}
