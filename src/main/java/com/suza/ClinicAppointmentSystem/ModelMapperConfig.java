package com.suza.ClinicAppointmentSystem;

import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper modelMapper = new ModelMapper();

        // Ignore null values during mapping (important for updates)
        modelMapper.getConfiguration()
                .setPropertyCondition(Conditions.isNotNull());

        return modelMapper;
    }
}