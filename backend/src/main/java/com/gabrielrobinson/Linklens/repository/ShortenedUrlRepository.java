package com.gabrielrobinson.Linklens.repository;

import com.gabrielrobinson.Linklens.model.ShortenedUrl;
import org.springframework.data.jpa.repository.JpaRepository;
// Optional is a java class that acts as a container that either contains
// a value or is empty.
// This will help reduce NullPointerExceptions
import java.util.Optional;

// Repository interface responsible for database operations
// involving ShortenedUrl entities.
//
// JpaRepository provides built-in methods such as save(),
// findById(), findAll(), deleteById(), and count().
//
// ShortenedUrl = Entity being managed
// Long = Data type of the entity's primary key
//
// Spring Data JPA automatically provides the implementation at runtime.

// This interface extends JpaRepository interface and Spring will
// define these methods at runtime

public interface ShortenedUrlRepository extends JpaRepository<ShortenedUrl, Long> {

    // Searches the database for a URL matching the given short code.
    // Returns an Optional containing the entity if found,
    // or an empty Optional if no matching record exists.
    Optional<ShortenedUrl> findByShortCode(String shortCode);

    // Checks whether a short code already exists in the database.
    // Used to help prevent duplicate short codes during generation.
    // Returns true if the code exists, otherwise false.
    boolean existsByShortCode(String shortCode);

}