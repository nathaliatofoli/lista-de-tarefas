package br.edu.projeto.listatarefas.tarefa;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class TarefaService {
    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public List<Tarefa> listar() {
        return repository.findAll(Sort.by("id"));
    }

    public Tarefa buscar(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tarefa não encontrada"));
    }

    @Transactional
    public Tarefa criar(TarefaEntrada entrada) {
        return repository.save(new Tarefa(entrada));
    }

    @Transactional
    public Tarefa atualizar(long id, TarefaEntrada entrada) {
        Tarefa tarefa = buscar(id);
        tarefa.atualizar(entrada);
        return tarefa;
    }

    @Transactional
    public void excluir(long id) {
        repository.delete(buscar(id));
    }
}
