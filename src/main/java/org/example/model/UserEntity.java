package org.example.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, nullable = false)
    private String email;

    private String role;

    private String nickname;

    private String country;

    @Column(length = 1000)
    private String description;

    private String avatarUrl;

    @Column(nullable = false, columnDefinition = "integer default 0")
    private int level = 1;

    @Column(nullable = false, columnDefinition = "integer default 0")
    private int visitedPagesCount = 0;

    @Column(nullable = false, columnDefinition = "integer default 0")
    private int uploadedContentCount = 0;

    private LocalDateTime registrationDate = LocalDateTime.now();

}