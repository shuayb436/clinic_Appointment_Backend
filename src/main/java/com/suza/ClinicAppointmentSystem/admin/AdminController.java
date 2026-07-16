// package com.suza.ClinicAppointmentSystem.admin;


// import org.springframework.web.bind.annotation.*;

// import com.suza.ClinicAppointmentSystem.admin.dto.CreateAdminRequest;
// import com.suza.ClinicAppointmentSystem.admin.dto.CreateDoctorRequest;

// import jakarta.validation.Valid;
// import lombok.RequiredArgsConstructor;


// @RestController
// @CrossOrigin(origins = "http://localhost:5173") 
// @RequestMapping("/api/v1/admin")//endpoint ndio sawa saw na api
// @RequiredArgsConstructor
// public class AdminController {


//     private final AdminService adminService;

//     // ADMIN creates doctor
//     @PostMapping("/create-doctor")
//     public String createDoctor(@Valid @RequestBody CreateDoctorRequest  request){

//         return adminService.createDoctor(request);

//     }



//     // ADMIN creates admin
//     @PostMapping("/create-admin")
//     public String createAdmin(@Valid @RequestBody CreateAdminRequest  request){

//         return adminService.createAdmin(request);

//     }


// }
package com.suza.ClinicAppointmentSystem.admin;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.suza.ClinicAppointmentSystem.admin.dto.AdminResponse;
import com.suza.ClinicAppointmentSystem.admin.dto.CreateAdminRequest;
import com.suza.ClinicAppointmentSystem.admin.dto.CreateDoctorRequest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor

public class AdminController {


    private final AdminService adminService;



    // CREATE DOCTOR
    @PostMapping("/create-doctor")
    public String createDoctor(
            @Valid @RequestBody CreateDoctorRequest request){

        return adminService.createDoctor(request);

    }



    // CREATE ADMIN
    @PostMapping("/create-admin")
    public String createAdmin(
            @Valid @RequestBody CreateAdminRequest request){

        return adminService.createAdmin(request);

    }




    // GET ALL ADMINS
    @GetMapping
    public List<AdminResponse> getAllAdmins(){

        return adminService.getAllAdmins();

    }



    // GET ADMIN BY ID
    @GetMapping("/{id}")
    public AdminResponse getAdminById(
            @PathVariable Long id){

        return adminService.getAdminById(id);

    }



    // UPDATE ADMIN
    @PutMapping("/{id}")
    public AdminResponse updateAdmin(
            @PathVariable Long id,
            @RequestBody CreateAdminRequest request){

        return adminService.updateAdmin(id,request);

    }




    // DELETE ADMIN
    @DeleteMapping("/{id}")
    public String deleteAdmin(
            @PathVariable Long id){

        return adminService.deleteAdmin(id);

    }


}