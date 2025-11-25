package tn.sesame.hrmanagement.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.List;
import java.util.*;


@Entity
@Accessors(fluent = true) // calling convention: user.email() instead of user.getEmail()
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@RequiredArgsConstructor(staticName = "of")
@AllArgsConstructor(access = AccessLevel.PUBLIC)
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    String email;
    String passwordHash;
    @ElementCollection(targetClass = Role.class, fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))

    Set<Role> roles = new HashSet<>();
    Boolean mfaenabled;
    String mfaSecret;

    Boolean emailVerified;
    Boolean accountLocked;
    Integer failedLoginAttempts;
    Instant lastLoginAt;
    Instant createdAt;
    Instant updatedAt;

}
