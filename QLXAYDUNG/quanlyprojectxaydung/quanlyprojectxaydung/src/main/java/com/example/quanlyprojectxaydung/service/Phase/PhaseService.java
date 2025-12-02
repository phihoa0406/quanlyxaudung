package com.example.quanlyprojectxaydung.service.Phase;

import com.example.quanlyprojectxaydung.bac.entity.PhaseBac;
import com.example.quanlyprojectxaydung.dto.PhaseDTO;
import com.example.quanlyprojectxaydung.nam.entity.PhaseNam;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PhaseService {

    List<?> getAllPhases(int idProject, String region);

    Object getPhaseById(int id, String region);

    //    ResponseEntity<?> addPhase(Object phase, String region, int idProject);
    ResponseEntity<?> addPhase(PhaseDTO dto, String region, int idProject);

    ResponseEntity<?> updatePhase(Object phase, String region);

    ResponseEntity<?> deletePhase(int id, String region);
}
