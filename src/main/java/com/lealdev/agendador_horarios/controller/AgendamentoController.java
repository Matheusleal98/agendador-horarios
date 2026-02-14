package com.lealdev.agendador_horarios.controller;

import com.lealdev.agendador_horarios.infrastructure.entity.Agendamento;
import com.lealdev.agendador_horarios.services.AgendamentoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/agendamentos")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    public AgendamentoController(AgendamentoService service) {
        this.agendamentoService = service;
    }

    @PostMapping
    public ResponseEntity<Agendamento> salvarAgendamento(@RequestBody Agendamento agendamento) {
        return ResponseEntity.accepted().body(agendamentoService.salvarAgendamento(agendamento));
    }

    @DeleteMapping
    public void deletarAgendamento(@RequestParam Long id) {
        agendamentoService.deletarAgendamento(id);
    }

    @GetMapping
    public ResponseEntity<List<Agendamento>> buscarAgendamentosDoDia(@RequestParam
                                                                     @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                                                                     LocalDate data) {
        return ResponseEntity.ok().body(agendamentoService.buscarAgendamentosDoDia(data));
    }

    @PutMapping
    public ResponseEntity<Agendamento> alterarAgendamentos(@RequestParam Long id,
                                                           @RequestBody Agendamento novoAgendamento) {
        return ResponseEntity.accepted().body(agendamentoService.alterarAgendamento(id, novoAgendamento));
    }
}

