package com.university.reservation.service.impl;

import com.university.reservation.dto.SalleDTO;
import com.university.reservation.model.Salle;
import com.university.reservation.repository.SalleRepository;
import com.university.reservation.service.SalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalleServiceImpl implements SalleService {

    @Autowired
    private SalleRepository salleRepository;

    @Override
    public List<SalleDTO> getSallesDisponibles() {
        return salleRepository.findByDisponibleTrue()
                .stream()
                .map(salle -> new SalleDTO(salle.getId(), salle.getNom(), salle.getCapacite()))
                .collect(Collectors.toList());
    }
}
