package com.utc.planificador.repository;

import com.utc.planificador.entity.TareasLaborales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TareasLaboralesRepository extends JpaRepository<TareasLaborales, Long> {
    List<TareasLaborales> findByEstado(String estado);
}