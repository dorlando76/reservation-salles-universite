package com.university.reservation.controller;

import com.university.reservation.dto.SalleDTO;
import com.university.reservation.service.SalleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/salles")
@Tag(name = "Salles", description = "Gestion des salles universitaires")
public class SalleController {

    @Autowired
    private SalleService salleService;

    @Operation(summary = "Lister les salles disponibles", description = "Retourne toutes les salles actuellement disponibles à la réservation")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Succès", content = @Content(array = @ArraySchema(schema = @Schema(implementation = SalleDTO.class)))),
        @ApiResponse(responseCode = "500", description = "Erreur interne du serveur")
    })
    @GetMapping("/disponibles")
    public ResponseEntity<List<SalleDTO>> getSallesDisponibles() {
        return ResponseEntity.ok(salleService.getSallesDisponibles());
    }
}
