package com.itsqmet.repository;
import com.itsqmet.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Repositorio para Inscripciones
public interface InscripcionRepository extends JpaRepository<com.itsqmet.entity.Inscripcion, Long> { }
