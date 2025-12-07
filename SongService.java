package com.example.demo.Service;

import com.example.demo.DTO.SongDTO;
import com.example.demo.Model.Artist;
import com.example.demo.Model.Song;
import com.example.demo.Repository.ArtistRepositoty;
import com.example.demo.Repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SongService {
    private final SongRepository songRepository;
    private final ArtistRepositoty artistRepository;

    public Song save(SongDTO dto) {
        Artist artist = artistRepository.findById(dto.getArtistId())
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        Song song = new Song();
        song.setTitle(dto.getTitle());
        song.setGenre(dto.getGenre());
        song.setArtist(artist);

        return songRepository.save(song);
    }

    public List<Song> list() {
        return songRepository.findAll();
    }

    public void delete(UUID id) {
        songRepository.deleteById(id);
    }
}
