package com.stis.togarental.service;

import com.stis.togarental.config.JwtService;
import com.stis.togarental.dto.AuthResponse;
import com.stis.togarental.dto.LoginRequest;
import com.stis.togarental.dto.RegisterRequest;
import com.stis.togarental.model.Admin;
import com.stis.togarental.model.Mahasiswa;
import com.stis.togarental.repository.AdminRepository;
import com.stis.togarental.repository.MahasiswaRepository;
import com.stis.togarental.util.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final MahasiswaRepository mahasiswaRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


    public AuthResponse register(RegisterRequest request) {
        if (request.getRole() == null) {
            throw new IllegalArgumentException("Peran (role) wajib diisi.");
        }

        UserDetails userDetails;
        if (request.getRole() == Role.ROLE_BAU) {

            var admin = Admin.builder()
                    .nip(request.getUsername())
                    .nama(request.getNama())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .email(request.getUsername() + "@stis.ac.id")
                    .build();
            userDetails = adminRepository.save(admin);
        } else {

            var mahasiswa = Mahasiswa.builder()
                    .nim(request.getUsername())
                    .nama(request.getNama())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .kelas(request.getKelas())
                    .prodi(request.getProdi())
                    .noTlp(request.getNoTlp())
                    .email(request.getUsername() + "@stis.ac.id")
                    .build();
            userDetails = mahasiswaRepository.save(mahasiswa);
        }


        var jwtToken = jwtService.generateToken(userDetails);
        return AuthResponse.builder().token(jwtToken).build();
    }


    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = adminRepository.findByNip(request.getUsername())
                .map(UserDetails.class::cast)
                .orElseGet(() -> mahasiswaRepository.findByNim(request.getUsername())
                        .orElseThrow(() -> new IllegalStateException("User tidak ditemukan setelah otentikasi")));

        var jwtToken = jwtService.generateToken(userDetails);
        return AuthResponse.builder().token(jwtToken).build();
    }
}