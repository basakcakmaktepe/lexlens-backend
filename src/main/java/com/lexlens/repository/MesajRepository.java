package com.lexlens.repository;

import com.lexlens.entity.Mesaj;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface MesajRepository extends JpaRepository<Mesaj, UUID> {

    List<Mesaj> findByOturumIdOrderByOlusturmaTarihiAsc(UUID oturumId);
}