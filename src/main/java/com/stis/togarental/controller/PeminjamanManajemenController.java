package com.stis.togarental.controller;

import com.stis.togarental.model.Peminjaman;
import com.stis.togarental.service.PeminjamanManajemenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/manajemen/peminjaman")
@RequiredArgsConstructor
public class PeminjamanManajemenController {

    private final PeminjamanManajemenService manajemenService;

    @GetMapping
    public ResponseEntity<List<Peminjaman>> getAllPeminjaman() {
        return ResponseEntity.ok(manajemenService.findAll());
    }

    @PatchMapping("/{id}/setujui")
    public ResponseEntity<Peminjaman> setujuiPeminjaman(@PathVariable Long id) {
        return ResponseEntity.ok(manajemenService.setujui(id));
    }

    @PatchMapping("/{id}/kembalikan")
    public ResponseEntity<Peminjaman> kembalikanToga(@PathVariable Long id) {
        return ResponseEntity.ok(manajemenService.kembalikan(id));
    }
}