package org.example.service;

import org.example.model.Meme;
import org.example.repository.MemeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemeService {
    private final MemeRepository memeRepository;

    public MemeService(MemeRepository memeRepository) {
        this.memeRepository = memeRepository;
    }

    public List<Meme> getAll() {
        return memeRepository.findAll();
    }

    public Meme getById(Long id) {
        return memeRepository.findById(id).orElse(null);
    }

    public Meme save(Meme meme) {
        return memeRepository.save(meme);
    }

    public void delete(Long id) {
        memeRepository.deleteById(id);
    }
}