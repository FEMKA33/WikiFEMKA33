package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.model.Music;
import org.example.repository.MusicRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MusicService {
    private final MusicRepository musicRepository;

    public List<Music> findAll() {
        return musicRepository.findAll();
    }

    public void save(Music music) {
        musicRepository.save(music);
    }

    public void deleteById(Long id) {
        musicRepository.deleteById(id);
    }

    public Music findById(Long id) {
        return musicRepository.findById(id).orElse(null);
    }
}