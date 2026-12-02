# Atividade 01 — Projeto Lista de Tarefas

API REST em Java com Spring Boot para cadastrar, consultar, atualizar e excluir tarefas. O Spring Data JPA grava as tarefas em um banco H2 local na pasta `dados/`.

## Como executar

Com JDK 17 (ou superior compatível) e Maven 3.6.3 (ou superior), abra o terminal na pasta do projeto e execute:

```shell
mvn spring-boot:run
```

A API estará em `http://localhost:8080/api/tarefas`.

## Endpoints

| Método | Caminho | Resultado |
| --- | --- | --- |
| GET | `/api/tarefas` | 200 com a lista de tarefas |
| GET | `/api/tarefas/{id}` | 200 com a tarefa solicitada |
| POST | `/api/tarefas` | 201 com a tarefa criada e o cabeçalho `Location` |
| PUT | `/api/tarefas/{id}` | 200 com a tarefa atualizada |
| DELETE | `/api/tarefas/{id}` | 204 sem corpo |

Um ID inexistente retorna 404. JSON inválido ou título em branco retorna 400. O título aceita até 120 caracteres e a descrição opcional até 1.000. Em POST e PUT, omitir `concluida` equivale a informar `false`. O PUT substitui os campos editáveis.

## Exemplo no PowerShell

```powershell
$url = 'http://localhost:8080/api/tarefas'
$corpo = @{ titulo = 'Estudar Spring Boot'; descricao = 'Revisar os endpoints'; concluida = $false }
$tarefa = Invoke-RestMethod -Uri $url -Method Post -ContentType 'application/json' -Body ($corpo | ConvertTo-Json)
Invoke-RestMethod -Uri $url
Invoke-RestMethod -Uri "$url/$($tarefa.id)"
$corpo.concluida = $true
Invoke-RestMethod -Uri "$url/$($tarefa.id)" -Method Put -ContentType 'application/json' -Body ($corpo | ConvertTo-Json)
Invoke-RestMethod -Uri "$url/$($tarefa.id)" -Method Delete
```

## Como o código se organiza

- `TarefaRestController` recebe as requisições e devolve as respostas HTTP.
- `TarefaEntrada` define e valida os campos enviados pelo cliente.
- `TarefaService` executa as operações e verifica se o ID existe.
- `TarefaRepository` acessa o banco por meio do Spring Data JPA.
- `Tarefa` representa os dados persistidos.
