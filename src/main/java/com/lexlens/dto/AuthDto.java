package com.lexlens.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class AuthDto {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class GirisIstegi {
        private String kullaniciAdi;
        private String sifre;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class GirisYaniti {
        private String token;
        private String kullaniciAdi;
        private String adSoyad;
        private String rol;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class KayitIstegi {
        private String kullaniciAdi;
        private String sifre;
        private String adSoyad;
    }
}