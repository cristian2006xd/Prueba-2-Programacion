package com.itsqmet.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //

    private String username; //
    private String password; // Se almacenará cifrada con BCrypt
    private String rol;      // Valores: ADMIN, DOCENTE, ESTUDIANTE
}
