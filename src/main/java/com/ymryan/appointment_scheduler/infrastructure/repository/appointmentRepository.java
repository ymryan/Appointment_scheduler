package com.ymryan.appointment_scheduler.infrastructure.repository;

import com.ymryan.appointment_scheduler.infrastructure.entity.Appointment;
import jakarta.transaction.Transactional;
import jdk.jfr.TransitionFrom;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface appointmentRepository extends JpaRepository<Appointment, Long> {

    Appointment findByServicoAndDataHoraAgendamentoBetween(String servico, LocalDateTime dateHoraInicio, LocalDateTime dateHoraFinal);

    @Transactional
    void deleteByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento,String cliente );

    List<Appointment> findByDataHoraAgendamentoBetween (LocalDateTime dateHoraInicio, LocalDateTime dateHoraFinal);

    Appointment findByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento,String cliente );

}
