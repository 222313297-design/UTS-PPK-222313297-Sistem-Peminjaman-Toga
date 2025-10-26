package com.stis.togarental.repository;

import com.stis.togarental.model.Toga;
import com.stis.togarental.util.Prodi;
import com.stis.togarental.util.StatusToga;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TogaRepository extends JpaRepository<Toga, Long> {


    Optional<Toga> findFirstByProdiAndUkuranAndStatus(Prodi prodi, String ukuran, StatusToga status);

    Optional<Toga> findByKodeUnikToga(String kodeUnikToga);

    List<Toga> findByProdi(Prodi prodi);


    List<Toga> findByStatus(StatusToga status);


    List<Toga> findByProdiAndStatus(Prodi prodi, StatusToga status);
}