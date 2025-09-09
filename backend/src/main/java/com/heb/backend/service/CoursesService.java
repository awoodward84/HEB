package com.heb.backend.service;

import com.heb.backend.dto.CoursesDto;
import com.heb.backend.entity.Courses;
import com.heb.backend.repository.CoursesRepository;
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
public class CoursesService {

    private final CoursesRepository coursesRepository;

    /**
     * Retrieves a paginated and searchable list of courses.
     * This method handles the dynamic query logic using JpaSpecificationExecutor.
     *
     * @param name Optional search term to filter by course name.
     * @param page The page number to retrieve.
     * @param size The number of items per page.
     * @return A Page of Courses.
     */
    public Page<CoursesDto> searchCourses(String name, int page, int size) {
        /**
         *
         * -> Symbolizes an anonymous function.
         * Case-insensitive when building the query.
         * Find all courses where the name attribute contains the provided string.
         * Can string together multiple where clauses in the List with the .add.
         */
        Pageable pageable = PageRequest.of(page, size);

        Specification<Courses> spec = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (name != null && !name.trim().isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        Page<Courses> coursesPage = coursesRepository.findAll(spec, pageable);
        return coursesPage.map(course -> {
            CoursesDto dto = new CoursesDto();
            dto.setId(course.getId());
            dto.setName(course.getName());
            dto.setCity(course.getCity());
            dto.setState(course.getState());
            dto.setPar(course.getPar());
            return dto;
        });
    }
}