package com.heb.backend.controller;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.heb.backend.dto.CoursesDto;
import com.heb.backend.dto.PlayersDto;
import com.heb.backend.dto.ScoresDto;
import com.heb.backend.service.CoursesService;
import com.heb.backend.service.CsvService;
import com.heb.backend.service.PlayersService;
import com.heb.backend.service.ScoresService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class GolfController {

    private CsvService csvService;
    private ScoresService scoresService;
    private PlayersService playersService;
    private CoursesService coursesService;
    private static final Logger LOG = LoggerFactory.getLogger(GolfController.class);

    /**
     * Endpoint uploads a csv of records to the database async. Fires and forgets
     * @param file CSV File to be uploaded
     * @return String response, telling user successfully accepted or not
     */
    @PostMapping("/upload-csv")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<String> uploadCsvFileToDatabase(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Empty file");  //400 response
            }
            if (!"text/csv".equals(file.getContentType())) {
                return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).body("Only CSV files are supported"); //415 response
            }

            LOG.info("CSV upload request received for file: {}", file.getOriginalFilename());
            csvService.processAndSaveCsvData(file);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("File upload initiated. Processing in progress.");  //202 response

        } catch (Exception e) {
            LOG.error("Error initiating file upload.", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error processing file: " + e.getMessage());    //500 response
        }
    }
    /**
     * Endpoint to retrieve scores with filtering and pagination.
     * @param page The page number to retrieve (0-indexed, default 0).
     * @param size The number of records per page (default 10).
     * @param playerId Optional ID to filter by player.
     * @param courseId Optional ID to filter by course.
     * @return A Page object containing scores and pagination information.
     */
    @GetMapping("/scores")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<Page<ScoresDto>> getScores(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Integer playerId,
            @RequestParam(required = false) Integer courseId) {
        try {
            Page<ScoresDto> scoresPage = scoresService.getScores(page, size, playerId, courseId);
            return ResponseEntity.ok(scoresPage);
        } catch (Exception e) {
            LOG.error("Error retrieving scores", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    /**
     * Endpoint to retrieve a paginated and searchable list of players.
     * @param name Optional search term to filter by player name.
     * @param page The page number to retrieve.
     * @param size The number of items per page.
     * @return A Page of Players.
     */
    @GetMapping("/players/search")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<Page<PlayersDto>> searchPlayers(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            Page<PlayersDto> playersPage = playersService.searchPlayers(name, page, size);
            return ResponseEntity.ok(playersPage);
        } catch (Exception e) {
            LOG.error("Error searching players", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    /**
     * Endpoint to retrieve a paginated and searchable list of courses.
     * @param name Optional search term to filter by course name.
     * @param page The page number to retrieve.
     * @param size The number of items per page.
     * @return A Page of Courses.
     */
    @GetMapping("/courses/search")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<Page<CoursesDto>> searchCourses(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            Page<CoursesDto> coursesPage = coursesService.searchCourses(name, page, size);
            return ResponseEntity.ok(coursesPage);
        } catch (Exception e) {
            LOG.error("Error searching courses", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
