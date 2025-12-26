package org.example.service;

import org.example.model.PomoykaPost;
import org.example.repository.PomoykaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PomoykaService {
    private final PomoykaRepository repo;

    public PomoykaService(PomoykaRepository repo) {
        this.repo = repo;
    }

    public List<PomoykaPost> getApprovedPosts() {
        return repo.findByApprovedTrue();
    }

    public List<PomoykaPost> getPendingPosts() {
        return repo.findByApprovedFalse();
    }

    public PomoykaPost save(PomoykaPost post) {
        return repo.save(post);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public void approve(Long id) {
        PomoykaPost post = repo.findById(id).orElse(null);
        if (post != null) {
            post.setApproved(true);
            repo.save(post);
        }
    }
}