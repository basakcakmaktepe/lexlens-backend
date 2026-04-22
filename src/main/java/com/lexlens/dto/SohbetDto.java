package com.lexlens.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;
import java.util.List;

public class SohbetDto {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SoruIstegi {
        private String soru;
        private UUID oturumId;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SoruYaniti {
        private UUID oturumId;
        private String yanit;
        private List<ReferansDto> referanslar;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReferansDto {
        private Integer maddeNo;
        private String maddeAdi;
        private String metin;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OturumDto {
        private UUID id;
        private String baslik;
        private String tarih;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MesajDto {
        private UUID id;
        private String rol;
        private String icerik;
        private String tarih;
    }
}