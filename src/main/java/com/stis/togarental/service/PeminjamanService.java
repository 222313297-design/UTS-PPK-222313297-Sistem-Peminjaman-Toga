package com.stis.togarental.service;

import com.stis.togarental.dto.TogaRequest;
import com.stis.togarental.model.Mahasiswa;
import com.stis.togarental.model.Peminjaman;
import com.stis.togarental.model.Toga;
import com.stis.togarental.repository.MahasiswaRepository;
import com.stis.togarental.repository.PeminjamanRepository;
import com.stis.togarental.repository.TogaRepository;
import com.stis.togarental.util.StatusPeminjaman;
import com.stis.togarental.util.StatusToga;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PeminjamanService {
    private final PeminjamanRepository peminjamanRepository;
    private final MahasiswaRepository mahasiswaRepository;
    private final TogaRepository togaRepository;

    @Transactional
    public Peminjaman ajukanPeminjaman(String nimMahasiswa, TogaRequest request) {
        Mahasiswa mahasiswa = mahasiswaRepository.findByNim(nimMahasiswa)
                .orElseThrow(() -> new RuntimeException("Mahasiswa tidak ditemukan"));

        Toga togaTersedia = togaRepository.findFirstByProdiAndUkuranAndStatus(request.getProdi(), request.getUkuran(), StatusToga.TERSEDIA)
                .orElseThrow(() -> new RuntimeException("Toga dengan spesifikasi yang diminta tidak tersedia"));

        togaTersedia.setStatus(StatusToga.DIPINJAM);
        togaRepository.save(togaTersedia);

        Peminjaman peminjaman = new Peminjaman();
        peminjaman.setMahasiswa(mahasiswa);
        peminjaman.setToga(togaTersedia);
        peminjaman.setTanggalAjuan(LocalDateTime.now());
        peminjaman.setStatus(StatusPeminjaman.MENUNGGU_PERSETUJUAN);

        return peminjamanRepository.save(peminjaman);
    }
}