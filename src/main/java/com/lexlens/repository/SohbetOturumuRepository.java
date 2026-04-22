package com.lexlens.repository;

import com.lexlens.entity.SohbetOturumu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface SohbetOturumuRepository extends JpaRepository<SohbetOturumu, UUID> {

    List<SohbetOturumu> findByKullaniciIdAndAktifTrueOrderByGuncellemeTarihiDesc(UUID kullaniciId);
}