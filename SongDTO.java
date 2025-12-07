package com.example.demo.DTO;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class SongDTO {
    private String title;
    private String genre;
    private UUID artistId;
}
