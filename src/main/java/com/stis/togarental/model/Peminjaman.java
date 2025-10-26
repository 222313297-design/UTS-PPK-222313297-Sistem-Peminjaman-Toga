package com.stis.togarental.model;

import com.stis.togarental.util.StatusPeminjaman;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
public class Peminjaman {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "mahasiswa_id", nullable = false)
    private Mahasiswa mahasiswa;

    @ManyToOne
    @JoinColumn(name = "toga_id")
    private Toga toga;

    private LocalDateTime tanggalAjuan;
    private LocalDateTime tanggalPinjam;
    private LocalDateTime tanggalJatuhTempo;
    private LocalDateTime tanggalKembali;

    @Enumerated(EnumType.STRING)
    private StatusPeminjaman status;

    private String catatanBau;
}