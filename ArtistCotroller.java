package com.example.demo.Controller;

import com.example.demo.Model.Artist;
import com.example.demo.Service.ArtistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/artist")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ArtistCotroller {
    private final ArtistService artistService;

    @PostMapping()
    public ResponseEntity<Artist> addArtist(@RequestBody Artist artist) {
        return ResponseEntity.status(HttpStatus.CREATED).body(artistService.save(artist));
    }

    @GetMapping()
    public ResponseEntity<List<Artist>> listArtists() {
        return ResponseEntity.ok(artistService.list());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artist> updateArtist(@PathVariable UUID id, @RequestBody Artist artist) {
        return ResponseEntity.ok(artistService.update(id, artist));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArtist(@PathVariable UUID id) {
        artistService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
