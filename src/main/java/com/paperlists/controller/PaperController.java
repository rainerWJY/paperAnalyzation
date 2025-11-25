package com.paperlists.controller;

import com.paperlists.entity.Paper;
import com.paperlists.repository.PaperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Paper operations
 */
@RestController
@RequestMapping("/api/papers")
public class PaperController {

    @Autowired
    private PaperRepository paperRepository;

    /**
     * Get all papers
     */
    @GetMapping
    public ResponseEntity<List<Paper>> getAllPapers() {
        List<Paper> papers = paperRepository.findAll();
        return ResponseEntity.ok(papers);
    }

    /**
     * Get paper by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Paper> getPaperById(@PathVariable Long id) {
        Optional<Paper> paper = paperRepository.findById(id);
        return paper.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create a new paper
     */
    @PostMapping
    public ResponseEntity<Paper> createPaper(@RequestBody Paper paper) {
        Paper savedPaper = paperRepository.save(paper);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPaper);
    }

    /**
     * Update an existing paper
     */
    @PutMapping("/{id}")
    public ResponseEntity<Paper> updatePaper(@PathVariable Long id, @RequestBody Paper paperDetails) {
        Optional<Paper> optionalPaper = paperRepository.findById(id);
        if (optionalPaper.isPresent()) {
            Paper paper = optionalPaper.get();
            paper.setTitle(paperDetails.getTitle());
            paper.setAuthors(paperDetails.getAuthors());
            paper.setConference(paperDetails.getConference());
            paper.setYear(paperDetails.getYear());
            paper.setAbstractText(paperDetails.getAbstractText());
            paper.setUrl(paperDetails.getUrl());
            Paper updatedPaper = paperRepository.save(paper);
            return ResponseEntity.ok(updatedPaper);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Delete a paper
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaper(@PathVariable Long id) {
        if (paperRepository.existsById(id)) {
            paperRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Find papers by conference
     */
    @GetMapping("/conference/{conference}")
    public ResponseEntity<List<Paper>> getPapersByConference(@PathVariable String conference) {
        List<Paper> papers = paperRepository.findByConference(conference);
        return ResponseEntity.ok(papers);
    }

    /**
     * Find papers by year
     */
    @GetMapping("/year/{year}")
    public ResponseEntity<List<Paper>> getPapersByYear(@PathVariable String year) {
        List<Paper> papers = paperRepository.findByYear(year);
        return ResponseEntity.ok(papers);
    }

    /**
     * Search papers by title keyword
     */
    @GetMapping("/search")
    public ResponseEntity<List<Paper>> searchPapers(@RequestParam String keyword) {
        List<Paper> papers = paperRepository.findByTitleContainingIgnoreCase(keyword);
        return ResponseEntity.ok(papers);
    }
}

