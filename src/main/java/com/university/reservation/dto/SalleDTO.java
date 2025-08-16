package com.university.reservation.dto;

public class SalleDTO {
    private Long id;
    private String nom;
    private int capacite;

    public SalleDTO(Long id, String nom, int capacite) {
        this.id = id;
        this.nom = nom;
        this.capacite = capacite;
    }

    // Getters and setters
}
