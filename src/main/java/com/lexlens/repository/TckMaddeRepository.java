package com.lexlens.repository;

import com.lexlens.entity.TckMadde;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TckMaddeRepository extends JpaRepository<TckMadde, UUID> {

    Optional<TckMadde> findByMaddeNo(Integer maddeNo);

    boolean existsByMaddeNo(Integer maddeNo);
}