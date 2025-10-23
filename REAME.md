# Sistema de Gerenciamento de Tarefas (CLI)

Um sistema simples de gerenciamento de tarefas (To-Do List) via linha de comando (CLI), desenvolvido inteiramente em Java puro. O projeto não utiliza bancos de dados externos; ele armazena as tarefas em memória (usando `java.util.List`) enquanto a aplicação está em execução.

## Funcionalidades

  * **CRUD completo de Tarefas:**
      * **Criar Tarefa:** Adicionar uma nova tarefa com título, descrição, prioridade e data de entrega.
      * **Listar Tarefas:** Exibir todas as tarefas cadastradas com seus detalhes.
      * **Atualizar Tarefa:** Modificar os dados de uma tarefa existente (título, descrição, prioridade, status e data).
      * **Deletar Tarefa:** Remover uma tarefa da lista pelo seu ID.
  * **Filtragem de Tarefas:**
      * **Filtrar por Status:** Visualizar apenas tarefas `PENDENTE`, `EM_ANDAMENTO` ou `CONCLUIDA`.
      * **Filtrar por Prioridade:** Visualizar apenas tarefas `ALTA`, `MEDIA` ou `BAIXA`.
  * **Interface de Linha de Comando:** Menu interativo para fácil navegação e uso.
  * **Validação de Entrada:** Tratamento de erros para entradas inválidas (números, datas no formato `dd/MM/yyyy`, e opções de `enum`).

## Requisitos

  * Java Development Kit (JDK) 8 ou superior (devido ao uso de `java.time.LocalDate` e Streams).

## Como Executar

1.  Salve todo o código fornecido em um único arquivo chamado `SistemaGerenciamentoTarefas.java`.
2.  Abra seu terminal ou prompt de comando.
3.  Navegue até o diretório onde você salvou o arquivo.
4.  Compile o arquivo Java:
    ```bash
    javac SistemaGerenciamentoTarefas.java
    ```
5.  Execute o programa:
    ```bash
    java SistemaGerenciamentoTarefas
    ```

## Como Usar

Ao executar o programa, um menu interativo será exibido. Basta digitar o número da opção desejada e pressionar Enter para interagir com o sistema.

```
--- Sistema de Gerenciamento de Tarefas ---
1. Criar Tarefa
2. Listar Tarefas
3. Atualizar Tarefa
4. Deletar Tarefa
5. Filtrar por Status
6. Filtrar por Prioridade
0. Sair
Escolha uma opção:
```

  * **Opção 1 (Criar):** Solicitará título, descrição, prioridade (`ALTA`, `MEDIA`, `BAIXA`) e data de entrega (`dd/MM/yyyy`).
  * **Opção 3 (Atualizar):** Solicitará o ID da tarefa e, em seguida, permitirá atualizar cada campo. Deixar um campo em branco manterá o valor atual.
  * **Opção 4 (Deletar):** Solicitará o ID da tarefa a ser removida.
  * **Opções 5 e 6 (Filtrar):** Solicitarão o status ou a prioridade desejada e exibirão uma lista filtrada.

## Estrutura do Código

O projeto está contido em um único arquivo, mas é estruturado em classes distintas para uma boa organização:

  * **`SistemaGerenciamentoTarefas`**: A classe principal (`main`) que controla o loop da aplicação, exibe o menu e gerencia a entrada do usuário (`Scanner`).
  * **`GerenciadorTarefas`**: Classe que contém a lógica de negócios (CRUD e filtros). Atua como a camada de serviço e armazena a lista de tarefas.
  * **`Tarefa`**: A classe de modelo (POJO) que representa uma tarefa e seus atributos (ID, título, status, etc.).
  * **`Prioridade` (enum)**: Define os níveis de prioridade (`ALTA`, `MEDIA`, `BAIXA`).
  * **`Status` (enum)**: Define os estados da tarefa (`PENDENTE`, `EM_ANDAMENTO`, `CONCLUIDA`).