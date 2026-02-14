package com.lealdev.agendador_horarios.infrastructure.repository;

import com.lealdev.agendador_horarios.infrastructure.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    boolean existsByServicoAndDataHoraAgendamentoBetween(String servico, LocalDateTime inicio, LocalDateTime fim);

    List<Agendamento> findAllByDataHoraAgendamentoBetween(LocalDateTime dataHoraInicial, LocalDateTime dataHoraFinal);
}
