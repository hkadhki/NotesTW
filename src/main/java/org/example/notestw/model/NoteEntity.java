package org.example.notestw.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NoteEntity {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private List<String> tags;
}
