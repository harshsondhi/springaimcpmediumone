package com.sondhi.harsh.harshmcppocone.mapper;


import com.sondhi.harsh.harshmcppocone.domain.MedicalHistory;
import com.sondhi.harsh.harshmcppocone.domain.Patient;
import com.sondhi.harsh.harshmcppocone.dto.MedicalHistoryDTO;
import org.springframework.stereotype.Component;

@Component
public class MedicalHistoryMapper {
    public MedicalHistory toMedicalHistory(MedicalHistoryDTO dto){
        if (dto == null) {
            return null;
        }

        MedicalHistory entity = new MedicalHistory();

        // Map simple fields
        entity.setVisitDate(dto.visitDate());
        entity.setDiagnosis(dto.diagnosis());
        entity.setTreatment(dto.treatment());
        entity.setNotes(dto.notes());
        entity.setPrescribedMedications(dto.prescribedMedications());
        entity.setDoctorName(dto.doctorName());
        entity.setVisitType(dto.visitType());

        // Map patientId to Patient entity
        if (dto.patientId() != null) {
            Patient patient = new Patient();
            patient.setId(dto.patientId());
            entity.setPatient(patient);
        }

        return entity;
    }

}

