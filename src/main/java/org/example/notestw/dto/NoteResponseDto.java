package org.example.notestw.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.notestw.model.NoteEntity;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class NoteResponseDto {
    private Long id;
    private String title;
    private String content;
    private List<String> tags;
    private LocalDateTime createdAt;
}
