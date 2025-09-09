package com.heb.backend.service;

import com.heb.backend.dto.PlayersDto;
import com.heb.backend.entity.Players;
import com.heb.backend.repository.PlayersRepository;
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
public class PlayersService {

    private final PlayersRepository playersRepository;

    /**
     * Retrieves a paginated and searchable list of players.
     * This method handles the dynamic query logic using JpaSpecificationExecutor.
     *
     * @param name Optional search term to filter by player name.
     * @param page The page number to retrieve.
     * @param size The number of items per page.
     * @return A Page of Players.
     */
    public Page<PlayersDto> searchPlayers(String name, int page, int size) {
        /**
         *
         * -> Symbolizes an anonymous function.
         * Case-insensitive when building the query.
         * Find all players where the name attribute contains the provided string.
         * Can string together multiple where clauses in the List with the .add.
         */
        Pageable pageable = PageRequest.of(page, size);
        Specification<Players> spec = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (name != null && !name.trim().isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        Page<Players> playersPage = playersRepository.findAll(spec, pageable);
        return playersPage.map(player -> {
            PlayersDto dto = new PlayersDto();
            dto.setId(player.getId());
            dto.setName(player.getName());
            dto.setHandicap(player.getHandicap());
            return dto;
        });
    }
}
