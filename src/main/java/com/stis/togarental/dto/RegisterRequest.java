package com.stis.togarental.dto;

import com.stis.togarental.util.Prodi;
import com.stis.togarental.util.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String nama;
    private String password;
    private String kelas;
    private Prodi prodi;
    private String noTlp;
    private Role role;
}