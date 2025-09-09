package com.heb.backend.service;

import com.heb.backend.entity.Scores;
import com.heb.backend.entity.Players;
import com.heb.backend.entity.Courses;
import com.heb.backend.repository.ScoresRepository;
import com.heb.backend.repository.PlayersRepository;
import com.heb.backend.repository.CoursesRepository;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvException;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;

@Service
@AllArgsConstructor
public class CsvService {

    private CoursesRepository coursesRepository;
    private PlayersRepository playersRepository;
    private ScoresRepository scoresRepository;
    private static final int BATCH_SIZE = 500;
    private static final Logger LOG = LoggerFactory.getLogger(CsvService.class);
    private static final String[] EXPECTED_CSV_HEADER = new String[]{
            "playerName", "playerHandicap", "courseName", "courseCity",
            "courseState", "coursePar", "score", "datePlayed"
    };

    /**
     * Public-facing method to process a file upload. It reads the file into memory
     * and then delegates the intensive processing to an asynchronous method.
     * This prevents a race condition with the temporary file being deleted.
     *
     * @param file The CSV file to process.
     */
    public void processAndSaveCsvData(MultipartFile file) throws IOException {
        byte[] fileBytes = file.getBytes(); //Reads into a byte array, prevents no such file exception
        String originalFilename = file.getOriginalFilename();

        processAndSaveCsvDataAsync(fileBytes, originalFilename);
    }

    /**
     * The core method for processing and saving CSV data.
     * Asynchronously, non-blocking execution
     *  Fire and forget approach
     * @param fileBytes The CSV file content as a byte array.
     * @param originalFilename The original filename of the CSV.
     */
    @Async
    @Transactional
    public void processAndSaveCsvDataAsync(byte[] fileBytes, String originalFilename) throws IOException {
        int lineCount = 0;

        try (Reader readerIn = new InputStreamReader(new ByteArrayInputStream(fileBytes));
             CSVReader reader = new CSVReaderBuilder(readerIn).build()) {

            // Read the header row and validate it
            String[] header = reader.readNext();
            if (!Arrays.equals(header, EXPECTED_CSV_HEADER)) {
                String providedHeader = Arrays.toString(header);
                String expectedHeader = Arrays.toString(EXPECTED_CSV_HEADER);
                throw new IOException("Invalid CSV header. Expected: " + expectedHeader + ", but got: " + providedHeader);
            }

            String[] nextLine;

            while ((nextLine = reader.readNext()) != null) {
                lineCount++;
                try {
                    // Check if the row has data and is not an empty row from extra line breaks
                    if (nextLine.length > 0 && !String.join("", nextLine).trim().isEmpty()) {
                        Players player = getOrCreatePlayer(nextLine[0], new BigDecimal(nextLine[1]));
                        Courses course = getOrCreateCourse(nextLine[2], nextLine[3], nextLine[4], Integer.parseInt(nextLine[5]));

                        Scores score = new Scores();
                        score.setPlayerId(player);
                        score.setCourseId(course);
                        score.setScore(Integer.parseInt(nextLine[6]));
                        score.setDatePlayed(LocalDate.parse(nextLine[7]));
                        score.setCreatedAt(LocalDateTime.now());

                        scoresRepository.save(score);
                    }

                } catch (Exception e) {
                    LOG.error("Skipping invalid row at line {}: {}", lineCount + 1, e.getMessage());
                }
            }
            LOG.info("Successfully processed {} rows from CSV file: {}", lineCount, originalFilename);
        } catch (CsvException | IOException e) {
            LOG.error("CSV parsing error at line {}: {}", lineCount + 1, e.getMessage());
        }
    }

    private Players getOrCreatePlayer(String playerName, BigDecimal playerHandicap) {
        return playersRepository.findByName(playerName)
                .orElseGet(() -> {
                    Players newPlayer = new Players();
                    newPlayer.setName(playerName);
                    newPlayer.setHandicap(playerHandicap);
                    newPlayer.setCreatedAt(LocalDateTime.now());
                    return playersRepository.save(newPlayer);
                });
    }

    private Courses getOrCreateCourse(String courseName, String courseCity, String courseState, int coursePar) {
        return coursesRepository.findByNameAndCityAndState(courseName, courseCity, courseState)
                .orElseGet(() -> {
                    Courses newCourse = new Courses();
                    newCourse.setName(courseName);
                    newCourse.setCity(courseCity);
                    newCourse.setState(courseState);
                    newCourse.setPar(coursePar);
                    newCourse.setCreatedAt(LocalDateTime.now());
                    return coursesRepository.save(newCourse);
                });
    }
}
