package com.sondhi.harsh.harshmcppocone.dto;

import com.sondhi.harsh.harshmcppocone.domain.VisitType;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record MedicalHistoryDTO(Long patientId,
                                LocalDate visitDate,
                                String diagnosis,
                                String treatment,
                                String notes,
                                String prescribedMedications,
                                String doctorName,
                                VisitType visitType) {
}