package com.sondhi.harsh.harshmcppocone.config;

import com.sondhi.harsh.harshmcppocone.service.MedicalHistoryService;
import com.sondhi.harsh.harshmcppocone.service.PtientService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ToolsConfig {
    @Bean
    public List<ToolCallback> findTools(PtientService patientService, MedicalHistoryService medicalHistoryService){
        return List.of(ToolCallbacks.from(patientService, medicalHistoryService));
    }

}
