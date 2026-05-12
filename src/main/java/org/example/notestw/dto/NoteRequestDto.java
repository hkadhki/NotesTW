package org.example.notestw.dto;

import lombok.Data;

import java.util.List;

@Data
public class NoteRequestDto {
    private String title;
    private String content;
    private List<String> tags;
}
