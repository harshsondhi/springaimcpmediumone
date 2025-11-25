package com.sondhi.harsh.harshmcppocone.service;


import com.sondhi.harsh.harshmcppocone.domain.MedicalHistory;
import com.sondhi.harsh.harshmcppocone.dto.MedicalHistoryDTO;
import com.sondhi.harsh.harshmcppocone.mapper.MedicalHistoryMapper;
import com.sondhi.harsh.harshmcppocone.repository.MedicalHistoryRepository;
import com.sondhi.harsh.harshmcppocone.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicalHistoryService {

    private final MedicalHistoryRepository medicalHistoryRepository;
    private final PatientRepository patientRepository;
    private final MedicalHistoryMapper medicalHistoryMapper;

    @Tool(name = "Get_Patient_full_Medical_History_by_Patient_ID",
            description = "Get Patient full Medical History by real Patient ID")
    public List<MedicalHistory> findByPatientId(Long patientId) {
        log.info("Getting Medical History by Patient Id: {}", patientId);
        return medicalHistoryRepository.findByPatientId(patientId);
    }

    @Tool(name = "Adding_Patient_new_Medical_History_by_Patient_ID",
            description = "Adding Patient new Medical History record by real Patient ID")
    public MedicalHistory add(MedicalHistoryDTO medicalHistoryDto) {
        // Check if the medical history already exists for the same patient and date
        var medicalHistoryExistingOptional =
                medicalHistoryRepository.findByPatientIdAndVisitDate(medicalHistoryDto.patientId(),
                        medicalHistoryDto.visitDate());

        if (medicalHistoryExistingOptional.isPresent()) {
            throw new IllegalStateException("Medical History already exists for the same Patient and Date");
        }

        var patient = patientRepository.findById(medicalHistoryDto.patientId())
                .orElseThrow(() -> new IllegalStateException("Patient not found"));

        var medicalHistory = medicalHistoryMapper.toMedicalHistory(medicalHistoryDto);
        medicalHistory.setPatient(patient);

        log.info("Adding new Medical History {}", medicalHistoryDto);
        return medicalHistoryRepository.save(medicalHistory);
    }










}
