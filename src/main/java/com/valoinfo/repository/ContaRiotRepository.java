package com.valoinfo.repository;

import com.valoinfo.model.ContaRiot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContaRiotRepository extends JpaRepository<ContaRiot, Long> {

    Optional<ContaRiot> findByNick(String nick);

    boolean existsByNick(String nick);
}