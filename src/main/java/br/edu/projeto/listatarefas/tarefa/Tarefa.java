package br.edu.projeto.listatarefas.tarefa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String titulo;

    @Column(length = 1000)
    private String descricao;

    @Column(nullable = false)
    private boolean concluida;

    protected Tarefa() {
    }

    Tarefa(TarefaEntrada entrada) {
        atualizar(entrada);
    }

    void atualizar(TarefaEntrada entrada) {
        titulo = entrada.titulo().strip();
        descricao = entrada.descricao();
        concluida = entrada.concluida();
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }
}
