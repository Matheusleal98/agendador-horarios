package com.lealdev.agendador_horarios.services;

import com.lealdev.agendador_horarios.infrastructure.entity.Agendamento;
import com.lealdev.agendador_horarios.infrastructure.repository.AgendamentoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository) {
        this.agendamentoRepository = agendamentoRepository;
    }

    public Agendamento salvarAgendamento(Agendamento agendamento) {
        LocalDateTime inicio = agendamento.getDataHoraAgendamento();
        String servico = agendamento.getServico();

        verificarDisponibilidade(servico, inicio);

        return agendamentoRepository.save(agendamento);
    }

    public void deletarAgendamento(Long id) {
        if (agendamentoRepository.existsById(id)) {
            agendamentoRepository.deleteById(id);
        }
    }

    public List<Agendamento> buscarAgendamentosDoDia(LocalDate data) {
        LocalDateTime primeiraHoraDia = data.atStartOfDay();
        LocalDateTime horaFimDia = data.atTime(23, 59, 59);

        return agendamentoRepository.findAllByDataHoraAgendamentoBetween(primeiraHoraDia, horaFimDia);
    }

    public Agendamento alterarAgendamento(Long id, Agendamento novoAgendamento) {
        return agendamentoRepository.findById(id).map(agendamentoExistente -> {
            LocalDateTime novaData = novoAgendamento.getDataHoraAgendamento();
            LocalDateTime dataAtual = agendamentoExistente.getDataHoraAgendamento();
            String novoServico = novoAgendamento.getServico();

            if (!dataAtual.equals(novaData) || !agendamentoExistente.getServico().equals(novoServico)) {
                verificarDisponibilidade(novoServico, novaData);
                agendamentoExistente.setDataHoraAgendamento(novaData);
                agendamentoExistente.setServico(novoServico);
                agendamentoExistente.setCliente(novoAgendamento.getCliente());

                agendamentoRepository.save(agendamentoExistente);
            }

            return agendamentoExistente;
        }).orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
    }

    private void verificarDisponibilidade(String servico, LocalDateTime inicio) {
        LocalDateTime fim = inicio.plusHours(1).minusSeconds(1);

        boolean ocupado = agendamentoRepository.existsByServicoAndDataHoraAgendamentoBetween(servico, inicio, fim);

        if (ocupado) {
            throw new RuntimeException("O horário solicitado para este serviço já está ocupado.");
        }
    }
}
