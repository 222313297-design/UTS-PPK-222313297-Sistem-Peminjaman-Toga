package com.stis.togarental.controller;

import com.stis.togarental.dto.TogaRequest;
import com.stis.togarental.model.Peminjaman;
import com.stis.togarental.service.PeminjamanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
@RestController
@RequestMapping("/api/peminjaman")
@RequiredArgsConstructor
public class PeminjamanController {

    private final PeminjamanService peminjamanService;

    @PostMapping("/ajukan")
    public ResponseEntity<Peminjaman> ajukanPeminjaman(
            @RequestBody TogaRequest request,
            Authentication authentication
    ) {
        String nimMahasiswa = authentication.getName();
        Peminjaman peminjamanBaru = peminjamanService.ajukanPeminjaman(nimMahasiswa, request);
        return ResponseEntity.ok(peminjamanBaru);
    }
}