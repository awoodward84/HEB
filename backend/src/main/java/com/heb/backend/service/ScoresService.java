package com.heb.backend.service;

import com.heb.backend.dto.ScoresDto;
import com.heb.backend.entity.Scores;
import com.heb.backend.repository.ScoresRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ScoresService {

    private final ScoresRepository scoresRepository;
    private static final String PLAYER_ID = "playerId";
    private static final String ID = "id";
    private static final String COURSE_ID = "courseId";
    /**
     * Retrieves a paginated list of scores with optional filtering by player and course.
     * This method builds a dynamic query using JpaSpecificationExecutor to handle a large number of records efficiently.
     *
     * @param page The page number (0-indexed).
     * @param size The number of records per page.
     * @param playerId The ID of the player to filter by, or null for all players.
     * @param courseId The ID of the course to filter by, or null for all courses.
     * @return A Page object containing the filtered and paginated scores.
     */
    public Page<ScoresDto> getScores(int page, int size, Integer playerId, Integer courseId) {
        /**
         *
         * -> Symbolizes an anonymous function.
         * Case-insensitive when building the query.
         * Find all scores where player id and coruse id is give (optional).
         * Can string together multiple where clauses in the List with the .add.
         */
        Pageable pageable = PageRequest.of(page, size);

        Specification<Scores> spec = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (playerId != null) {     //Filter by player id
                predicates.add(criteriaBuilder.equal(root.get(PLAYER_ID).get(ID), playerId));
            }
            if (courseId != null) {     //Filter by course id
                predicates.add(criteriaBuilder.equal(root.get(COURSE_ID).get(ID), courseId));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        Page<Scores> scoresPage = scoresRepository.findAll(spec, pageable);
        return scoresPage.map(score -> {
            ScoresDto dto = new ScoresDto();
            dto.setId(score.getId());
            dto.setPlayerName(score.getPlayerId().getName());
            dto.setPlayerHandicap(score.getPlayerId().getHandicap().doubleValue());
            dto.setCourseName(score.getCourseId().getName());
            dto.setCourseCity(score.getCourseId().getCity());
            dto.setCourseState(score.getCourseId().getState());
            dto.setScore(score.getScore());
            dto.setDatePlayed(score.getDatePlayed());
            return dto;
        });
    }
}
