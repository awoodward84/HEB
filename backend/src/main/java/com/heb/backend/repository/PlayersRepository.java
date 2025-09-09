package com.heb.backend.repository;


import com.heb.backend.entity.Players;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PlayersRepository extends JpaRepository<Players, Integer>, JpaSpecificationExecutor<Players> {

    Optional<Players> findByName(String name);
}
