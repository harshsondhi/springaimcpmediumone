package com.sondhi.harsh.harshmcppocone.mapper;

import com.sondhi.harsh.harshmcppocone.domain.Patient;
import com.sondhi.harsh.harshmcppocone.dto.PatientDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


@Component
public class PatientMapper {

    public Patient toPatient(PatientDTO patientDto) {
        if (patientDto == null) {
            return null;
        }

        Patient patient = new Patient();
        patient.setFirstName(patientDto.firstName());
        patient.setLastName(patientDto.lastName());
        patient.setDateOfBirth(patientDto.dateOfBirth());
        patient.setRegistrationDate(getCurrentDate());

        return patient;
    }

    private LocalDate getCurrentDate() {
        return LocalDate.now();
    }
}