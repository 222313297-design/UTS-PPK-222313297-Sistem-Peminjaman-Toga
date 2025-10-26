package com.stis.togarental.controller;

import com.stis.togarental.model.Peminjaman;
import com.stis.togarental.model.Toga;
import com.stis.togarental.repository.PeminjamanRepository;
import com.stis.togarental.repository.TogaRepository;
import com.stis.togarental.util.Prodi;
import com.stis.togarental.util.StatusPeminjaman;
import com.stis.togarental.util.StatusToga;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/toga")
@Tag(name = "3. Manajemen Toga", description = "Endpoint untuk mengelola dan mencari data inventaris toga.")
@RequiredArgsConstructor
public class TogaController {

    private final TogaRepository togaRepository;
    private final PeminjamanRepository peminjamanRepository;

    @Operation(
            summary = "Menambah Stok Toga (Khusus Admin)",
            description = "Endpoint untuk Admin (BAU) menambahkan satu atau lebih data toga baru ke inventaris. Dapat menerima satu objek JSON atau sebuah array objek JSON."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Data toga berhasil disimpan."),
            @ApiResponse(responseCode = "403", description = "Akses ditolak (bukan admin).")
    })
    @SecurityRequirement(name = "bearerAuth")
    @PostMapping
    public ResponseEntity<List<Toga>> addToga(@RequestBody List<Toga> togaList) {
        List<Toga> savedTogas = togaRepository.saveAll(togaList);
        return ResponseEntity.ok(savedTogas);
    }

    @Operation(
            summary = "Melihat Semua Toga",
            description = "Mengambil daftar lengkap semua data toga yang ada di sistem."
    )
    @SecurityRequirement(name = "bearerAuth")
    @GetMapping
    public ResponseEntity<List<Toga>> getAllToga() {
        return ResponseEntity.ok(togaRepository.findAll());
    }

    @Operation(
            summary = "Mencari Toga Berdasarkan Kriteria",
            description = "Melakukan pencarian toga berdasarkan kriteria opsional seperti prodi dan status ketersediaan."
    )
    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/cari")
    public ResponseEntity<List<Toga>> cariToga(
            @RequestParam(required = false) Prodi prodi,
            @RequestParam(required = false) StatusToga status
    ) {
        if (prodi != null && status != null) {
            return ResponseEntity.ok(togaRepository.findByProdiAndStatus(prodi, status));
        } else if (prodi != null) {
            return ResponseEntity.ok(togaRepository.findByProdi(prodi));
        } else if (status != null) {
            return ResponseEntity.ok(togaRepository.findByStatus(status));
        } else {
            return ResponseEntity.ok(togaRepository.findAll());
        }
    }

    @Operation(
            summary = "Mengecek Status Spesifik Toga",
            description = "Mengecek status sebuah toga spesifik berdasarkan kode uniknya. Jika sedang dipinjam, akan menampilkan detail peminjamannya."
    )
    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/{kodeUnik}/status")
    public ResponseEntity<?> getTogaStatus(@PathVariable String kodeUnik) {
        Toga toga = togaRepository.findByKodeUnikToga(kodeUnik)
                .orElseThrow(() -> new RuntimeException("Toga dengan kode " + kodeUnik + " tidak ditemukan"));

        if (toga.getStatus() == StatusToga.DIPINJAM) {
            Peminjaman peminjamanAktif = peminjamanRepository.findByTogaAndStatus(toga, StatusPeminjaman.DIPINJAM)
                    .orElse(null);
            if (peminjamanAktif != null) {
                return ResponseEntity.ok(peminjamanAktif);
            }
        }
        return ResponseEntity.ok(toga);
    }
}