package com.example.demo.Service;

import com.example.demo.Model.Artist;
import com.example.demo.Repository.ArtistRepositoty;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ArtistService {
    private final ArtistRepositoty artistRepositoty;

    public Artist save (Artist artist) {
        return artistRepositoty.save(artist);
    }

    public List<Artist> list(){
        return artistRepositoty.findAll();
    }

    public Artist update(UUID id, Artist newArtist) {
        return artistRepositoty.findById(id)
                .map(artist -> {
                    artist.setName(newArtist.getName());
                    return artistRepositoty.save(artist);
                })
                .orElseThrow(() -> new RuntimeException("Artist not found"));
    }

    public void delete (UUID id) {
         artistRepositoty.deleteById(id);
    }
}
