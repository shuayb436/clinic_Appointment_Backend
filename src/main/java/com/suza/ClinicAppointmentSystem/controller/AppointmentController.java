package com.suza.ClinicAppointmentSystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suza.ClinicAppointmentSystem.dto.AppointmentDto;
// import com.suza.ClinicAppointmentSystem.services.appointmentService;
import com.suza.ClinicAppointmentSystem.services.AppointmentService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/v1/appointment")
@RequiredArgsConstructor
public class AppointmentController {
    
    private final AppointmentService appointmentService;

    @PostMapping
    public AppointmentDto createAppoinment(@RequestBody AppointmentDto dto){
        return appointmentService.createAppoinment(dto);
    }
//@RequestBody AppointmentDto dto= dto ni variable kinakuja kwa user kinachokuja
// lazima kifanane na appoimetn ni kma data type example int x 10, kma dto ina name date
//bx appointment ifanane lzm iwe na name na date 
 
    @GetMapping
    public List<AppointmentDto> getAllAppointment() {
        return appointmentService.getAllAppointment();
    }
    //getallAppointment  hii ni mathod AppointmentDto hii ni retrun kma ni int x 10 alafu madhali tunachuku all ndan y method hatupitishi parameter
    //alafu return inarejesha nini jina la tuliodeclare appointmentService juu alafu ile method ambayo tyr ipo kweny services kitakachorejeshwa kitapit hpo
    //mara nyingi return ifanane saw saw na AppointmentDto  

    @GetMapping("/{id}")
    public AppointmentDto getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }
    //id maanake achukue kwa kutumia id @PathViriable maaanek kianchipita marameter inayokua ni id na chini yke inapita(id) inapelek kweny services km value ni id

    @PutMapping("/{id}")
    public AppointmentDto editAppointmentById(@PathVariable Long id, @RequestBody AppointmentDto dto) {
        return appointmentService.editAppointmentById(id,dto);
    }
    //uki delete lazm kwa id alafu lazima itafutwe id gn alagu ipite body kitu gn kinakujma kuappdate kweny lile body
    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id){
        appointmentService.deleteAppointment(id);
        return "Appointment deleted successfully";
    }

    // @DeleteMapping("/{id}")
    // public Void deleteAppointment(@PathVariable Long id){
    //     appointmentService.deleteAppointment(id);
    // }
}
