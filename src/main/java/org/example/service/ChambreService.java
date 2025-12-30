package org.example.service;

import org.example.dto.ChambreRequest;
import org.example.dto.ChambreResponse;

import java.util.List;

public interface ChambreService {
    List<ChambreResponse> getAllChambres();
    List<ChambreResponse> getAvailableChambres();
    ChambreResponse getChambreById(Long id);
    ChambreResponse createChambre(ChambreRequest chambreRequest);
    ChambreResponse updateChambre(Long id, ChambreRequest chambreRequest);
    void deleteChambre(Long id);
}
