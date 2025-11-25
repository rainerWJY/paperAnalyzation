package com.paperlists.repository;

import com.paperlists.entity.Paper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Paper entity
 */
@Repository
public interface PaperRepository extends JpaRepository<Paper, Long> {

    /**
     * Find papers by conference name
     */
    List<Paper> findByConference(String conference);

    /**
     * Find papers by year
     */
    List<Paper> findByYear(String year);

    /**
     * Find papers by conference and year
     */
    List<Paper> findByConferenceAndYear(String conference, String year);

    /**
     * Find papers containing title keyword
     */
    List<Paper> findByTitleContainingIgnoreCase(String keyword);
}

