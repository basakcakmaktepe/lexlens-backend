package com.lexlens.controller;

import com.lexlens.dto.AuthDto;
import com.lexlens.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/giris")
    public ResponseEntity<AuthDto.GirisYaniti> girisYap(
            @RequestBody AuthDto.GirisIstegi istek) {
        try {
            AuthDto.GirisYaniti yanit = authService.girisYap(istek);
            return ResponseEntity.ok(yanit);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/kayit")
    public ResponseEntity<String> kayitOl(
            @RequestBody AuthDto.KayitIstegi istek) {
        try {
            authService.kayitOl(istek);
            return ResponseEntity.ok("Kayit basarili");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}