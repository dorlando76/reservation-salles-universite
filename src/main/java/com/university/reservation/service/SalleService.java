package com.university.reservation.service;

import com.university.reservation.dto.SalleDTO;
import java.util.List;

public interface SalleService {
    List<SalleDTO> getSallesDisponibles();
}
