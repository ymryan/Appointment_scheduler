package com.ymryan.appointment_scheduler.services;

import com.ymryan.appointment_scheduler.infrastructure.entity.Appointment;
import com.ymryan.appointment_scheduler.infrastructure.repository.appointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@RequiredArgsConstructor
@Service

public class appointmentService {

    private final appointmentRepository appointmentRepository;

    public Appointment saveApponitment(Appointment appointment){

        LocalDateTime timeAppointment = appointment.getDataHoraAgendamento();
        LocalDateTime timeFim = appointment.getDataHoraAgendamento().plusHours(1);
        Appointment agendados = appointmentRepository.findByServicoAndDataHoraAgendamentoBetween(appointment.getServico(),timeAppointment, timeFim);

        if (Objects.nonNull(agendados)) {
            throw new RuntimeException("Horario preenchido");

        }
        return appointmentRepository.save(appointment);
    }

    public void deletarAppointment(LocalDateTime dataHoraAgendamento,String cliente){

        appointmentRepository.deleteByDataHoraAgendamentoAndCliente(dataHoraAgendamento,cliente);


    }

    public List<Appointment> buscarAppointmentDay (LocalDate data){
        LocalDateTime primeiraHoraDia = data.atStartOfDay();
        LocalDateTime horaFinalDia = data.atTime(23, 59,59);

        return appointmentRepository.findByDataHoraAgendamentoBetween(primeiraHoraDia, horaFinalDia);

    }
    public Appointment alterarAppointment(Appointment Appointment, String cliente, LocalDateTime dataHoraAgendamento){
        Appointment agenda = appointmentRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento,cliente );
        if (Objects.isNull(agenda)) {
            throw new RuntimeException("Horario não está preenchido");
        }
        Appointment.setId(agenda.getId());
        return appointmentRepository.save(Appointment);

    }
}

