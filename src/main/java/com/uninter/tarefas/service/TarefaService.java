package com.uninter.tarefas.service;

import com.uninter.tarefas.domain.Tarefa;
import com.uninter.tarefas.dto.TarefaDto;
import com.uninter.tarefas.repositories.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    @Autowired
    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public List<Tarefa> listarTarefas() {
        return tarefaRepository.findAll();
    }

    public Tarefa criarTarefa(TarefaDto TarefaDto) {
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(TarefaDto.getTitulo());
        tarefa.setDescricao(TarefaDto.getDescricao());
        tarefa.setResponsavel(TarefaDto.getResponsavel());
        tarefa.setConcluida(TarefaDto.isConcluida());
        return tarefaRepository.save(tarefa);
    }

    public Tarefa atualizarTarefa(Long id, Tarefa tarefaAtualizada) {
        Optional<Tarefa> tarefaExistente = tarefaRepository.findById(id);

        if (tarefaExistente.isPresent()) {
            Tarefa tarefa = tarefaExistente.get();
            tarefa.setTitulo(tarefaAtualizada.getTitulo());
            tarefa.setDescricao(tarefaAtualizada.getDescricao());
            tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
            tarefa.setConcluida(tarefaAtualizada.isConcluida());
            return tarefaRepository.save(tarefa);
        } else {
            throw new RuntimeException("Tarefa com ID " + id + " não encontrada.");
        }
    }

    public void deletarTarefa(Long id) {
        if (!tarefaRepository.existsById(id)) {
            throw new RuntimeException("Tarefa com ID " + id + " não encontrada.");
        }
        tarefaRepository.deleteById(id);
    }
}
