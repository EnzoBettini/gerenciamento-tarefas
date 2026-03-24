package com.eb.gerenciamentotarefas.repository;

import com.eb.gerenciamentotarefas.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
