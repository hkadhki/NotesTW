package org.example.notestw.mapper;

import org.example.notestw.dto.NoteRequestDto;
import org.example.notestw.dto.NoteResponseDto;
import org.example.notestw.model.NoteEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class NoteMapper {
    public NoteEntity toEntity(NoteRequestDto dto) {
        return new NoteEntity(
                null,
                dto.getTitle(),
                dto.getContent(),
                LocalDateTime.now(),
                dto.getTags() != null ? dto.getTags() : List.of()
        );
    }

    public NoteResponseDto toDto(NoteEntity entity) {
        return new NoteResponseDto(
                entity.getId(),
                entity.getTitle(),
                entity.getContent(),
                entity.getTags(),
                entity.getCreatedAt()
        );
    }
}
