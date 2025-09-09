package com.heb.backend.repository;

import com.heb.backend.entity.Scores;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScoresRepository extends JpaRepository<Scores, Integer>, JpaSpecificationExecutor<Scores> {


    /**
     * Retrieves a list of all scores.
     * This method is added to support the new `GET /scores` endpoint that returns all scores.
     */
    @NonNull
    List<Scores> findAll();
}
