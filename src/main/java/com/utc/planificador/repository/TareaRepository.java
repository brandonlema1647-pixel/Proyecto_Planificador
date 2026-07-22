package com.utc.planificador.repository;

import com.utc.planificador.entity.TareaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<TareaEntity, Long> {
    List<TareaEntity> findByEstado(String estado);
}