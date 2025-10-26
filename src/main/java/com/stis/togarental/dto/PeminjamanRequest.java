package com.stis.togarental.dto;

import com.stis.togarental.util.Prodi;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class PeminjamanRequest {
    private String nimMahasiswa;
    private Prodi prodi;
    private String ukuran;
}