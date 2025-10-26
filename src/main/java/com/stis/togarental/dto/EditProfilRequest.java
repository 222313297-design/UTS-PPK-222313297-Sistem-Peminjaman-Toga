package com.stis.togarental.dto;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class EditProfilRequest {
    private String nama;
    private String kelas;
    private String noTlp;
}