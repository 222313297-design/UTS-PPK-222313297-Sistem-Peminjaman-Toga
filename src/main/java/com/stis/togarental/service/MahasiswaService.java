package com.stis.togarental.service;

import com.stis.togarental.dto.EditProfilRequest;
import com.stis.togarental.dto.GantiPasswordRequest;
import com.stis.togarental.model.Mahasiswa;
import com.stis.togarental.repository.MahasiswaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MahasiswaService {

    private final MahasiswaRepository mahasiswaRepository;
    private final PasswordEncoder passwordEncoder;


    public Mahasiswa getProfil(String nim) {
        return mahasiswaRepository.findByNim(nim)
                .orElseThrow(() -> new RuntimeException("Profil mahasiswa tidak ditemukan"));
    }


    public Mahasiswa updateProfil(String nim, EditProfilRequest request) {
        Mahasiswa mahasiswa = mahasiswaRepository.findByNim(nim)
                .orElseThrow(() -> new RuntimeException("Profil mahasiswa tidak ditemukan"));

        mahasiswa.setNama(request.getNama());
        mahasiswa.setKelas(request.getKelas());
        mahasiswa.setNoTlp(request.getNoTlp());

        return mahasiswaRepository.save(mahasiswa);
    }


    public void gantiPassword(String nim, GantiPasswordRequest request) {
        Mahasiswa mahasiswa = mahasiswaRepository.findByNim(nim)
                .orElseThrow(() -> new RuntimeException("Profil mahasiswa tidak ditemukan"));
        if (!passwordEncoder.matches(request.getPasswordLama(), mahasiswa.getPassword())) {
            throw new IllegalStateException("Password lama yang Anda masukkan salah.");
        }
        mahasiswa.setPassword(passwordEncoder.encode(request.getPasswordBaru()));
        mahasiswaRepository.save(mahasiswa);
    }


    @Transactional
    public void hapusAkun(String nim) {
        Mahasiswa mahasiswa = mahasiswaRepository.findByNim(nim)
                .orElseThrow(() -> new RuntimeException("Profil mahasiswa tidak ditemukan"));
        mahasiswaRepository.delete(mahasiswa);
    }
}