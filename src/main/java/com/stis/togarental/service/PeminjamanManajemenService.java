package com.stis.togarental.service;

import com.stis.togarental.model.Peminjaman;
import com.stis.togarental.model.Toga;
import com.stis.togarental.repository.PeminjamanRepository;
import com.stis.togarental.repository.TogaRepository;
import com.stis.togarental.util.StatusPeminjaman;
import com.stis.togarental.util.StatusToga;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PeminjamanManajemenService {

    private final PeminjamanRepository peminjamanRepository;
    private final TogaRepository togaRepository;

    public List<Peminjaman> findAll() {
        return peminjamanRepository.findAll();
    }

    @Transactional
    public Peminjaman setujui(Long peminjamanId) {
        Peminjaman peminjaman = peminjamanRepository.findById(peminjamanId)
                .orElseThrow(() -> new RuntimeException("Data peminjaman tidak ditemukan"));

        peminjaman.setStatus(StatusPeminjaman.DISETUJUI);
        peminjaman.setTanggalPinjam(LocalDateTime.now());
        peminjaman.setTanggalJatuhTempo(LocalDateTime.now().plusDays(7));

        return peminjamanRepository.save(peminjaman);
    }

    @Transactional
    public Peminjaman kembalikan(Long peminjamanId) {
        Peminjaman peminjaman = peminjamanRepository.findById(peminjamanId)
                .orElseThrow(() -> new RuntimeException("Data peminjaman tidak ditemukan"));

        Toga toga = peminjaman.getToga();
        toga.setStatus(StatusToga.TERSEDIA);
        togaRepository.save(toga);

        peminjaman.setStatus(StatusPeminjaman.SELESAI);
        peminjaman.setTanggalKembali(LocalDateTime.now());

        return peminjamanRepository.save(peminjaman);
    }
}