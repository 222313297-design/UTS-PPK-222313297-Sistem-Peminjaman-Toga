package com.stis.togarental.model;

import com.stis.togarental.util.Prodi;
import com.stis.togarental.util.StatusToga;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Toga {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String kodeUnikToga;

    @Enumerated(EnumType.STRING)
    private Prodi prodi;

    private String ukuran;

    @Enumerated(EnumType.STRING)
    private StatusToga status;
}