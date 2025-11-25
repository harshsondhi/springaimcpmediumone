package com.sondhi.harsh.harshmcppocone.service;


import com.sondhi.harsh.harshmcppocone.domain.Patient;
import com.sondhi.harsh.harshmcppocone.dto.PatientDTO;
import com.sondhi.harsh.harshmcppocone.mapper.PatientMapper;
import com.sondhi.harsh.harshmcppocone.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PtientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Tool(name="find_all_patients", description = "Find a complete list of Patients")
    public List<Patient> findAll(){
        log.info("Finding all patients");
        return  patientRepository.findAll();
    }

    @Tool(name = "Find_Patient_by_Last_Name", description = "Find Patient by given Last Name")
    public List<Patient> findByLastName(String lastName){
        log.info("Finding Patient by Last Name {}", lastName);
        return patientRepository.findByLastName(lastName);
    }

    @Tool(name = "Find_Patient_by_Fist_And_Last_Name", description = "Find Patient by given Fist And Last Name")
    public List<Patient> findByFirstNameAndLastName(String firstName, String lastName){
        log.info("Finding Patient by First Name {} and Last Name {}", firstName, lastName);
        return patientRepository.findByFirstNameAndLastName(firstName, lastName);
    }


    @Tool(name = "Find_Patient_by_Fist_And_Last_Name_and_Date_of_Birth",
            description = "Find Patient by given Fist And Last Name and Date of Birth")
    public Optional<Patient> findByFirstNameAndLastNameAndDateOfBirth(String firstName,
                                                                      String lastName,
                                                                      LocalDate dateOfBirth){
        log.info("Finding Patient by First Name {} and Last Name {} and Date of Birth {}",
                firstName, lastName, dateOfBirth);
        return patientRepository.findByFirstNameAndLastNameAndDateOfBirth(firstName, lastName, dateOfBirth);
    }



    @Tool(name = "Adding_new_Patient",
            description = "Adding new Patient information")
    public Patient add(PatientDTO patientDto) {
        Optional<Patient> patientExistingOptional
                = patientRepository.findByFirstNameAndLastNameAndDateOfBirth(patientDto.firstName(),
                patientDto.lastName(),
                patientDto.dateOfBirth());

        if (patientExistingOptional.isPresent()) {
            throw new IllegalArgumentException("Patient already exists");
        }

        log.info("Adding new Patient {}", patientDto);
        return patientRepository.save(patientMapper.toPatient(patientDto));
    }









}
