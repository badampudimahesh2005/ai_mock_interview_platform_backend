package com.project.interview_ai.user.entity;

import com.project.interview_ai.user.enums.Role;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    private String id;

    private String name;

    private  String email;

    private String password;

    private Role role;

    private String profileImage;

    private String bio;

    private String targetRole;

    private List<String> skills;

    private Integer experienceYears;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
