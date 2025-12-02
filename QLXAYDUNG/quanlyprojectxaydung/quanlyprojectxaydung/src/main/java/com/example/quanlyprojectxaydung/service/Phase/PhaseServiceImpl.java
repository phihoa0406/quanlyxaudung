package com.example.quanlyprojectxaydung.service.Phase;

import com.example.quanlyprojectxaydung.bac.entity.PhaseBac;
import com.example.quanlyprojectxaydung.bac.entity.ProjectBac;
import com.example.quanlyprojectxaydung.bac.repository.PhaseBacRepository;
import com.example.quanlyprojectxaydung.bac.repository.ProjectBacRepository;
import com.example.quanlyprojectxaydung.dto.PhaseDTO;
import com.example.quanlyprojectxaydung.nam.entity.PhaseNam;
import com.example.quanlyprojectxaydung.nam.entity.ProjectNam;
import com.example.quanlyprojectxaydung.nam.repository.PhaseNamRepository;
import com.example.quanlyprojectxaydung.nam.repository.ProjectNamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.List;
import java.util.Map;

@Service
public class PhaseServiceImpl implements PhaseService {

    @Autowired
    private ProjectBacRepository projectBacRepository;

    @Autowired
    private ProjectNamRepository projectNamRepository;

    @Autowired
    private PhaseBacRepository phaseBacRepo;

    @Autowired
    private PhaseNamRepository phaseNamRepo;

    @Override
    public List<?> getAllPhases(int idProject, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            return phaseBacRepo.findByProject_IdProject(idProject);
//                return phaseBacRepo.findAll();
        } else {
            return phaseNamRepo.findByProject_IdProject(idProject);
        }
    }

    @Override
    public Object getPhaseById(int id, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            return phaseBacRepo.findById(id).orElse(null);
        } else {
            return phaseNamRepo.findById(id).orElse(null);
        }
    }

    //        @Override
//    public ResponseEntity<?> addPhase(Object phase, String region) {
//        if ("BAC".equalsIgnoreCase(region)) {
//            phaseBacRepo.save((PhaseBac) phase);
//        } else {
//            phaseNamRepo.save((PhaseNam) phase);
//        }
//        return ResponseEntity.ok("Thêm phase thành công");
//    }
    @Override
    public ResponseEntity<?> addPhase(PhaseDTO dto, String region, int idProject) {
        try {

            // =============== DB BẮC ===============
            if ("BAC".equalsIgnoreCase(region)) {

                ProjectBac project = projectBacRepository.findById(idProject)
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy project BAC"));

                PhaseBac phase = new PhaseBac();
                phase.setPhaseName(dto.getPhaseName());
                phase.setStartDate(dto.getStartDate());
                phase.setEndDate(dto.getEndDate());
                phase.setStatus(dto.getStatus());
                phase.setProject(project);

                PhaseBac saved = phaseBacRepo.save(phase);
                return ResponseEntity.status(HttpStatus.CREATED).body(saved);
            }

            // =============== DB NAM ===============
            ProjectNam project = projectNamRepository.findById(idProject)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy project NAM"));

            PhaseNam phase = new PhaseNam();
            phase.setPhaseName(dto.getPhaseName());
            phase.setStartDate(dto.getStartDate());
            phase.setEndDate(dto.getEndDate());
            phase.setStatus(dto.getStatus());
            phase.setProject(project);

            PhaseNam saved = phaseNamRepo.save(phase);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi khi thêm phase: " + e.getMessage());
        }
    }


    @Override
    public ResponseEntity<?> updatePhase(Object phase, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            phaseBacRepo.save((PhaseBac) phase);
        } else {
            phaseNamRepo.save((PhaseNam) phase);
        }
        return ResponseEntity.ok("Cập nhật phase thành công");
    }

    @Override
    public ResponseEntity<?> deletePhase(int id, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            phaseBacRepo.deleteById(id);
        } else {
            phaseNamRepo.deleteById(id);
        }
        return ResponseEntity.ok("Xóa phase thành công");
    }
}
