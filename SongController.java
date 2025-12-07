package com.example.demo.Controller;

import com.example.demo.DTO.SongDTO;
import com.example.demo.Model.Song;
import com.example.demo.Service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/song")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SongController {
    private final SongService songService;

    @PostMapping()
    public ResponseEntity<Song> save(@RequestBody SongDTO songDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(songService.save(songDTO));
    }

    @GetMapping()
    public ResponseEntity<List<Song>> findAll() {
        return ResponseEntity.ok(songService.list());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        songService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
