package br.edu.projeto.listatarefas.tarefa;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TarefaEntrada(
        @NotBlank @Size(max = 120) String titulo,
        @Size(max = 1000) String descricao,
        boolean concluida
) {
}
