package com.example.client_service.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity  // ====================
@Data    // =====================
@NoArgsConstructor  // =================
@AllArgsConstructor // ====++++++
public class Client {

    @Id  // &&&
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-incrémentation
    private Long id;

    private String nom;  // Nom du client
    private Float age;   // Âge du client

    // &&&&
}
