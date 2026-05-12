package org.example.notestw.mapper;

import org.example.notestw.dto.NoteRequestDto;
import org.example.notestw.dto.NoteResponseDto;
import org.example.notestw.model.NoteEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class NoteMapperTest {

    private NoteMapper noteMapper;

    @BeforeEach
    void setUp() {
        noteMapper = new NoteMapper();
    }


    @Test
    void toResponseEntityToDtoCorrectlyTest() {
        //given
        LocalDateTime now = LocalDateTime.now();
        NoteEntity entity = new NoteEntity(
                1L,
                "title",
                "content",
                now,
                List.of("tag1", "tag2")
        );

        //when
        NoteResponseDto response = noteMapper.toDto(entity);

        //then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("title", response.getTitle());
        assertEquals("content", response.getContent());
        assertEquals(now, response.getCreatedAt());
        assertEquals(2, response.getTags().size());
        assertTrue(response.getTags().containsAll(List.of("tag1", "tag2")));
    }

    @Test
    void toEntityDtoToEntityCorrectlyTest() {
        //given
        NoteRequestDto request = new NoteRequestDto();
        request.setTitle("title");
        request.setContent("content");
        request.setTags(List.of("tag1"));

        //when
        NoteEntity entity = noteMapper.toEntity(request);

        //then
        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals("title", entity.getTitle());
        assertEquals("content", entity.getContent());
        assertNotNull(entity.getCreatedAt());
        assertEquals(1, entity.getTags().size());
        assertEquals("tag1", entity.getTags().get(0));
    }

    @Test
    void toEntityNullTagsCorrectlyTest() {
        //given
        NoteRequestDto request = new NoteRequestDto();
        request.setTitle("title");
        request.setContent("content");
        request.setTags(null);

        //when
        NoteEntity entity = noteMapper.toEntity(request);

        //then
        assertNotNull(entity);
        assertNotNull(entity.getTags());
        assertTrue(entity.getTags().isEmpty());
    }
}
