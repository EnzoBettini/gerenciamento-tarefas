package com.eb.gerenciamentotarefas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity(name = "Tarefa")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_tarefa")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ds_tarefa", nullable = false)
    private String descricao;

    @Column(name = "dt_vencimento", nullable = false)
    private LocalDate dataVencimento;

    @Column(name = "fl_concluida", nullable = false)
    private Boolean concluida;

}
