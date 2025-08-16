package com.university.reservation.service;

import com.university.reservation.dto.SalleDTO;
import com.university.reservation.model.Salle;
import com.university.reservation.repository.SalleRepository;
import com.university.reservation.service.impl.SalleServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SalleServiceTest {

    @Mock
    private SalleRepository salleRepository;

    @InjectMocks
    private SalleServiceImpl salleService;

    @Test
    void testGetSallesDisponibles() {
        Salle salle = new Salle();
        salle.setNom("Salle A");
        salle.setCapacite(30);
        salle.setDisponible(true);

        when(salleRepository.findByDisponibleTrue()).thenReturn(List.of(salle));

        List<SalleDTO> result = salleService.getSallesDisponibles();
        assertEquals(1, result.size());
        assertEquals("Salle A", result.get(0).getNom());
    }
}
