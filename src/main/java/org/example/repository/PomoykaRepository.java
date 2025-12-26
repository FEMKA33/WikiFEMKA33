package org.example.repository;

import org.example.model.PomoykaPost;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PomoykaRepository extends JpaRepository<PomoykaPost, Long> {
    List<PomoykaPost> findByApprovedTrue();
    List<PomoykaPost> findByApprovedFalse();
}