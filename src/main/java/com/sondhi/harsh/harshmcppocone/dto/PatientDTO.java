package com.sondhi.harsh.harshmcppocone.dto;


import lombok.Builder;

import java.time.LocalDate;

@Builder
public record PatientDTO(String firstName, String lastName, LocalDate dateOfBirth) {
}
