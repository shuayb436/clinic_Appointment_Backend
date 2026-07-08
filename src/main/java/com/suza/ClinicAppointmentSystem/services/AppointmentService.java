package com.suza.ClinicAppointmentSystem.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.AppointmentDto;
import com.suza.ClinicAppointmentSystem.repository.AppointmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    
    private final AppointmentRepository appointmentRepository;

    public AppointmentDto createAppoinment(AppointmentDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createAppoinment'");
    }

    public List<AppointmentDto> getAllAppointment() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllAppointment'");
    }

	public AppointmentDto getAppointmentById(Long id) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'getAppointmentById'");
	}

    public AppointmentDto editAppointmentById(Long id, AppointmentDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'editAppointmentById'");
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
    


}
