package com.ymryan.appointment_scheduler.controller;

import com.ymryan.appointment_scheduler.infrastructure.entity.Appointment;
import com.ymryan.appointment_scheduler.services.appointmentService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/appointment")
@RequiredArgsConstructor

public class AppointmentController {

    private final appointmentService appointmentService;

    @PostMapping
    public ResponseEntity<Appointment> saveAppointment(@RequestBody Appointment Appointment){
        return ResponseEntity.accepted().body(appointmentService.saveApponitment(Appointment));
    }
    @DeleteMapping
    public ResponseEntity<Void> deleteAppointment(@RequestParam String cliente,
                                                  @RequestParam LocalDateTime dataHoraAgendamento){

       appointmentService.deletarAppointment(dataHoraAgendamento,cliente);

       return ResponseEntity.noContent().build();
    }
    @GetMapping
    public ResponseEntity<List<Appointment>> buscarAppointmentDia(@RequestParam LocalDate data){

        return ResponseEntity.ok().body(appointmentService.buscarAppointmentDay(data));
    }
    @PutMapping
    public ResponseEntity<Appointment> alterarAppointment(@RequestBody Appointment appointment,
                                                          @RequestParam String cliente,
                                                          @RequestParam LocalDateTime dataHoraAgendamento){

        return ResponseEntity.accepted().body(appointmentService.alterarAppointment(appointment,cliente,dataHoraAgendamento));

    }
}
