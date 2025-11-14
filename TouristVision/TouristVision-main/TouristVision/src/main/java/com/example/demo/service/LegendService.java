package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.demo.dto.LegendRequest;
import com.example.demo.dto.LegendResponse;

public interface LegendService {

    List<LegendResponse> getAllLegends();

    // ID cambiado a Integer
    LegendResponse getById(Integer id);

    // ID cambiado a Integer
    LegendResponse create(Integer idPlace, LegendRequest legendRequest);

    // ID cambiado a Integer
    LegendResponse update(Integer id, LegendRequest legendRequest);

    // ¡Método deleteLegend(Integer id) ELIMINADO!
    
    // Métodos de búsqueda
    Page<LegendResponse> findByPlaceName(String placeName, Pageable pageable);

    Page<LegendResponse> findByStateName(String stateName, Pageable pageable);

    Page<LegendResponse> findByMunicipalityStateName(String municipalityName, Pageable pageable);

}