package com.example.quanlyprojectxaydung.controller;

import com.example.quanlyprojectxaydung.bac.entity.PhaseBac;
import com.example.quanlyprojectxaydung.dto.PhaseDTO;
import com.example.quanlyprojectxaydung.service.Phase.PhaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/phases")
public class PhaseController {

    @Autowired
    private PhaseService phaseService;

    @GetMapping
    public List<?> getAll(@RequestParam int idProject, @RequestParam String region) {
        return phaseService.getAllPhases(idProject, region);
    }

    @GetMapping("/{id}")
    public Object getById(@PathVariable int id,
                          @RequestParam String region) {
        return phaseService.getPhaseById(id, region);
    }

    //    @PostMapping
//    public ResponseEntity<?> add(@RequestBody Object phase,
//                                 @RequestParam String region) {
//        return phaseService.addPhase(phase, region);
//    }
    @PostMapping
    public ResponseEntity<?> addPhase(
            @RequestBody PhaseDTO dto,
            @RequestParam String region,
            @RequestParam int idProject
    ) {
        return phaseService.addPhase(dto, region, idProject);
    }


    @PutMapping
    public ResponseEntity<?> update(@RequestBody Object phase,
                                    @RequestParam String region) {
        return phaseService.updatePhase(phase, region);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id,
                                    @RequestParam String region) {
        return phaseService.deletePhase(id, region);
    }
}
