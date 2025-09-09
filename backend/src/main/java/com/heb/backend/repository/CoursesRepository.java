package com.heb.backend.repository;


import com.heb.backend.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * JPA Specification allows for pageable and allows for flexible queries.
 * Also provides cleaner.... Do not have to explicitly write all queries down in repository.
 */
@Repository
public interface CoursesRepository extends JpaRepository<Courses, Integer>, JpaSpecificationExecutor<Courses> {

   Optional<Courses> findByNameAndCityAndState(String courseName, String city, String state);
}
