package com.lexlens.service;

import com.lexlens.dto.SohbetDto;
import com.lexlens.entity.Kullanici;
import com.lexlens.entity.Mesaj;
import com.lexlens.entity.SohbetOturumu;
import com.lexlens.repository.KullaniciRepository;
import com.lexlens.repository.MesajRepository;
import com.lexlens.repository.SohbetOturumuRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SohbetService {

    private final SohbetOturumuRepository oturumRepository;
    private final MesajRepository mesajRepository;
    private final KullaniciRepository kullaniciRepository;

    public SohbetService(
            SohbetOturumuRepository oturumRepository,
            MesajRepository mesajRepository,
            KullaniciRepository kullaniciRepository) {
        this.oturumRepository = oturumRepository;
        this.mesajRepository = mesajRepository;
        this.kullaniciRepository = kullaniciRepository;
    }

    public SohbetDto.SoruYaniti soruSor(SohbetDto.SoruIstegi istek, String kullaniciAdi) {

        Kullanici kullanici = kullaniciRepository
                .findByKullaniciAdi(kullaniciAdi)
                .orElseThrow(() -> new RuntimeException("Kullanici bulunamadi"));

        // Oturum bul veya yeni oluştur
        SohbetOturumu oturum;
        if (istek.getOturumId() != null) {
            oturum = oturumRepository.findById(istek.getOturumId())
                    .orElseGet(() -> yeniOturumOlustur(kullanici, istek.getSoru()));
        } else {
            oturum = yeniOturumOlustur(kullanici, istek.getSoru());
        }

        // Kullanıcı mesajını kaydet
        Mesaj kullaniciMesaj = Mesaj.builder()
                .oturum(oturum)
                .rol(Mesaj.MesajRol.KULLANICI)
                .icerik(istek.getSoru())
                .build();
        mesajRepository.save(kullaniciMesaj);

        // Şimdilik mock yanıt — Ollama entegrasyonunda değişecek
        String mockYanit = "Bu soru için TCK araştırması yapılıyor: " + istek.getSoru();

        // Asistan mesajını kaydet
        Mesaj asistanMesaj = Mesaj.builder()
                .oturum(oturum)
                .rol(Mesaj.MesajRol.ASISTAN)
                .icerik(mockYanit)
                .modelAdi("mock-model")
                .build();
        mesajRepository.save(asistanMesaj);

        return SohbetDto.SoruYaniti.builder()
                .oturumId(oturum.getId())
                .yanit(mockYanit)
                .referanslar(List.of())
                .build();
    }

    public List<SohbetDto.OturumDto> oturumlariGetir(String kullaniciAdi) {

        Kullanici kullanici = kullaniciRepository
                .findByKullaniciAdi(kullaniciAdi)
                .orElseThrow(() -> new RuntimeException("Kullanici bulunamadi"));

        return oturumRepository
                .findByKullaniciIdAndAktifTrueOrderByGuncellemeTarihiDesc(kullanici.getId())
                .stream()
                .map(o -> SohbetDto.OturumDto.builder()
                        .id(o.getId())
                        .baslik(o.getBaslik())
                        .tarih(o.getOlusturmaTarihi().toString())
                        .build())
                .collect(Collectors.toList());
    }

    public List<SohbetDto.MesajDto> mesajlariGetir(UUID oturumId) {

        return mesajRepository
                .findByOturumIdOrderByOlusturmaTarihiAsc(oturumId)
                .stream()
                .map(m -> SohbetDto.MesajDto.builder()
                        .id(m.getId())
                        .rol(m.getRol().name())
                        .icerik(m.getIcerik())
                        .tarih(m.getOlusturmaTarihi().toString())
                        .build())
                .collect(Collectors.toList());
    }

    private SohbetOturumu yeniOturumOlustur(Kullanici kullanici, String ilkSoru) {
        String baslik = ilkSoru.length() > 50
                ? ilkSoru.substring(0, 50) + "..."
                : ilkSoru;

        SohbetOturumu oturum = SohbetOturumu.builder()
                .kullanici(kullanici)
                .baslik(baslik)
                .aktif(true)
                .build();

        return oturumRepository.save(oturum);
    }
}