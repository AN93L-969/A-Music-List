package com.angel.AMusicList.repository;

import com.angel.AMusicList.modelos.Cantante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CantanteRepository extends JpaRepository<Cantante, Integer> {
}
