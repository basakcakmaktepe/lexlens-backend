package com.lexlens.service;

import com.lexlens.dto.AuthDto;
import com.lexlens.entity.Kullanici;
import com.lexlens.repository.KullaniciRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final KullaniciRepository kullaniciRepository;

    public AuthDto.GirisYaniti girisYap(AuthDto.GirisIstegi istek) {

        Kullanici kullanici = kullaniciRepository
                .findByKullaniciAdi(istek.getKullaniciAdi())
                .orElseThrow(() -> new RuntimeException("Kullanici bulunamadi"));

        // Şimdilik şifre kontrolü basit tutuyoruz
        // JWT entegrasyonunda düzelteceğiz
        if (!istek.getSifre().equals("admin123")) {
            throw new RuntimeException("Sifre yanlis");
        }

        return AuthDto.GirisYaniti.builder()
                .kullaniciAdi(kullanici.getKullaniciAdi())
                .adSoyad(kullanici.getAdSoyad())
                .rol(kullanici.getRol().name())
                .token("mock-token-" + kullanici.getKullaniciAdi())
                .build();
    }

    public void kayitOl(AuthDto.KayitIstegi istek) {

        if (kullaniciRepository.existsByKullaniciAdi(istek.getKullaniciAdi())) {
            throw new RuntimeException("Bu kullanici adi zaten kullaniliyor");
        }

        Kullanici kullanici = Kullanici.builder()
                .kullaniciAdi(istek.getKullaniciAdi())
                .sifreHash(istek.getSifre())
                .adSoyad(istek.getAdSoyad())
                .rol(Kullanici.Rol.KULLANICI)
                .build();

        kullaniciRepository.save(kullanici);
    }
}