package com.stis.togarental.repository;

import com.stis.togarental.model.Peminjaman;
import com.stis.togarental.model.Toga;
import com.stis.togarental.util.StatusPeminjaman;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PeminjamanRepository extends JpaRepository<Peminjaman, Long> {
    Optional<Peminjaman> findByTogaAndStatus(Toga toga, StatusPeminjaman status);
}