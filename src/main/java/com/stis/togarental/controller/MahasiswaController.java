package com.stis.togarental.controller;

import com.stis.togarental.dto.EditProfilRequest;
import com.stis.togarental.dto.GantiPasswordRequest;
import com.stis.togarental.model.Mahasiswa;
import com.stis.togarental.service.MahasiswaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/profil")
@RequiredArgsConstructor
public class MahasiswaController {

    private final MahasiswaService mahasiswaService;


    @GetMapping
    public ResponseEntity<Mahasiswa> getMyProfil(Authentication authentication) {
        String nim = authentication.getName();
        return ResponseEntity.ok(mahasiswaService.getProfil(nim));
    }

    @PutMapping
    public ResponseEntity<Mahasiswa> updateMyProfil(Authentication authentication, @RequestBody EditProfilRequest request) {
        String nim = authentication.getName();
        return ResponseEntity.ok(mahasiswaService.updateProfil(nim, request));
    }


    @PatchMapping("/ganti-password")
    public ResponseEntity<String> gantiPassword(Authentication authentication, @RequestBody GantiPasswordRequest request) {
        String nim = authentication.getName();
        mahasiswaService.gantiPassword(nim, request);
        return ResponseEntity.ok("Password berhasil diubah.");
    }


    @DeleteMapping
    public ResponseEntity<String> hapusAkun(Authentication authentication) {
        String nim = authentication.getName();
        mahasiswaService.hapusAkun(nim);
        return ResponseEntity.ok("Akun Anda telah berhasil dihapus secara permanen.");
    }
}