package com.empresa.paymentservice.infrastructure.adapters.output.persistence.user;

import jakarta.persistence.*;
import lombok.*;

/**
 * UserEntity - El papá de la relación
 */
@Entity
@Table(name = "users") // Nombre de la tabla en tu PostgreSQL de Docker
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID Autoincremental
    private Long id;

    @Column(nullable = false)
    private String name;
}
