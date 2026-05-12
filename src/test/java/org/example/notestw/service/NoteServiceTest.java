package org.example.notestw.service;

import org.example.notestw.dto.NoteRequestDto;
import org.example.notestw.dto.NoteResponseDto;
import org.example.notestw.exception.NoteNotFoundException;
import org.example.notestw.mapper.NoteMapper;
import org.example.notestw.model.NoteEntity;
import org.example.notestw.repository.NoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NoteServiceTest {

    @Mock
    private NoteRepository noteRepository;

    @Mock
    private NoteMapper noteMapper;

    @InjectMocks
    private NoteService noteService;

    private NoteRequestDto validRequest;
    private NoteEntity mockEntity;
    private NoteResponseDto mockResponse;
    private final LocalDateTime now = LocalDateTime.now();

    @BeforeEach
    void setUp() {
        validRequest = new NoteRequestDto();
        validRequest.setTitle("title");
        validRequest.setContent("content");
        validRequest.setTags(List.of("tag1", "tag2"));

        mockEntity = new NoteEntity(1L, "title", "content", now, List.of("tag1", "tag2"));

        mockResponse = new NoteResponseDto(1L, "title", "content", List.of("tag1", "tag2"),  now);
    }

    @Test
    void createNoteNoteResponseDtoValidTest() {

        when(noteMapper.toEntity(validRequest)).thenReturn(mockEntity);
        when(noteRepository.save(any(NoteEntity.class))).thenReturn(mockEntity);
        when(noteMapper.toDto(mockEntity)).thenReturn(mockResponse);

        NoteResponseDto result = noteService.createNote(validRequest);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("title", result.getTitle());
        assertEquals("content", result.getContent());
        assertEquals(now, result.getCreatedAt());
        assertEquals(2, result.getTags().size());
        assertTrue(result.getTags().containsAll(List.of("tag1", "tag2")));

        verify(noteMapper, times(1)).toEntity(validRequest);
        verify(noteRepository, times(1)).save(mockEntity);
        verify(noteMapper, times(1)).toDto(mockEntity);
    }


    @Test
    void createNoteThrowIllegalArgumentExceptionBlankTitleTest() {
        validRequest.setTitle("   ");

        assertThrows(IllegalArgumentException.class, () -> noteService.createNote(validRequest));
        
        verify(noteMapper, never()).toEntity(any());
        verify(noteRepository, never()).save(any());
    }

    @Test
    void getNoteByIdWhenNoteExistsTest() {

        when(noteRepository.findById(1L)).thenReturn(Optional.of(mockEntity));
        when(noteMapper.toDto(mockEntity)).thenReturn(mockResponse);

        NoteResponseDto result = noteService.getNoteById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(noteMapper, times(1)).toDto(mockEntity);
    }

    @Test
    void getNoteByIdNoteNotFoundExceptionTest() {

        when(noteRepository.findById(11111L)).thenReturn(Optional.empty());

        assertThrows(NoteNotFoundException.class, () -> noteService.getNoteById(11111L));
        verify(noteMapper, never()).toDto(any());
    }

    @Test
    void getAllNotesNoTagProvidedTest() {

        when(noteRepository.findAll()).thenReturn(List.of(mockEntity));
        when(noteMapper.toDto(mockEntity)).thenReturn(mockResponse);

        List<NoteResponseDto> results = noteService.getAllNotes(null);

        assertEquals(1, results.size());
        verify(noteMapper, times(1)).toDto(mockEntity);
    }

    @Test
    void getAllNotesWhenTagIsProvidedTest() {

        NoteEntity personalEntity = new NoteEntity(2L, "Test", "Test", LocalDateTime.now(), List.of("test"));

        when(noteRepository.findAll()).thenReturn(List.of(mockEntity, personalEntity));
        when(noteMapper.toDto(mockEntity)).thenReturn(mockResponse);

        List<NoteResponseDto> workNotes = noteService.getAllNotes("tag1");

        assertEquals(1, workNotes.size());
        assertEquals("title", workNotes.get(0).getTitle());

        verify(noteMapper, times(1)).toDto(mockEntity);
        verify(noteMapper, never()).toDto(personalEntity);
    }

    @Test
    void updateNoteValidTest() {
        NoteRequestDto updateRequest = new NoteRequestDto();
        updateRequest.setTitle("newTitle");
        updateRequest.setContent("newContent");

        NoteResponseDto updatedResponse = new NoteResponseDto(1L, "newTitle", "newContent", List.of("tag1", "tag2") ,LocalDateTime.now() );

        when(noteRepository.findById(1L)).thenReturn(Optional.of(mockEntity));
        when(noteRepository.save(any(NoteEntity.class))).thenReturn(mockEntity);
        when(noteMapper.toDto(mockEntity)).thenReturn(updatedResponse);

        NoteResponseDto result = noteService.updateNote(1L, updateRequest);

        assertNotNull(result);
        assertEquals("newTitle", result.getTitle());
        verify(noteMapper, times(1)).toDto(mockEntity);
    }

    @Test
    void deleteNoteExistsTest() {
        when(noteRepository.deleteById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> noteService.deleteNote(1L));
        verify(noteRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteNoteDoesNotExistTest() {
        when(noteRepository.deleteById(99L)).thenReturn(false);

        assertThrows(NoteNotFoundException.class, () -> noteService.deleteNote(99L));
    }
}
