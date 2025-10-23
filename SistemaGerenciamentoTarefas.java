import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;

enum Prioridade {
    ALTA,
    MEDIA,
    BAIXA
}

enum Status {
    PENDENTE,
    EM_ANDAMENTO,
    CONCLUIDA
}

class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private Status status;
    private LocalDate dataDeEntrega;

    public Tarefa(int id, String titulo, String descricao, Prioridade prioridade, LocalDate dataDeEntrega) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.dataDeEntrega = dataDeEntrega;
        this.status = Status.PENDENTE;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDataDeEntrega() {
        return dataDeEntrega;
    }

    public void setDataDeEntrega(LocalDate dataDeEntrega) {
        this.dataDeEntrega = dataDeEntrega;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Tarefa [ID=" + id + 
               ", Título=" + titulo + 
               ", Descrição=" + descricao + 
               ", Prioridade=" + prioridade + 
               ", Status=" + status + 
               ", Data de Entrega=" + dataDeEntrega.format(formatter) + "]";
    }
}

class GerenciadorTarefas {
    private List<Tarefa> tarefas;
    private int proximoId;

    public GerenciadorTarefas() {
        this.tarefas = new ArrayList<>();
        this.proximoId = 1;
    }

    public Tarefa criarTarefa(String titulo, String descricao, Prioridade prioridade, LocalDate dataDeEntrega) {
        Tarefa novaTarefa = new Tarefa(proximoId++, titulo, descricao, prioridade, dataDeEntrega);
        tarefas.add(novaTarefa);
        return novaTarefa;
    }

    public List<Tarefa> listarTarefas() {
        return new ArrayList<>(tarefas);
    }

    public Tarefa buscarTarefaPorId(int id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                return tarefa;
            }
        }
        return null;
    }

    public boolean atualizarTarefa(int id, String novoTitulo, String novaDescricao, Prioridade novaPrioridade, Status novoStatus, LocalDate novaData) {
        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa != null) {
            tarefa.setTitulo(novoTitulo);
            tarefa.setDescricao(novaDescricao);
            tarefa.setPrioridade(novaPrioridade);
            tarefa.setStatus(novoStatus);
            tarefa.setDataDeEntrega(novaData);
            return true;
        }
        return false;
    }

    public boolean deletarTarefa(int id) {
        Tarefa tarefaParaRemover = buscarTarefaPorId(id);
        if (tarefaParaRemover != null) {
            tarefas.remove(tarefaParaRemover);
            return true;
        }
        return false;
    }

    public List<Tarefa> filtrarPorStatus(Status status) {
        return tarefas.stream()
                .filter(t -> t.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Tarefa> filtrarPorPrioridade(Prioridade prioridade) {
        return tarefas.stream()
                .filter(t -> t.getPrioridade() == prioridade)
                .collect(Collectors.toList());
    }
}

public class SistemaGerenciamentoTarefas {
    
    private static GerenciadorTarefas gerenciador = new GerenciadorTarefas();
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        boolean executando = true;
        while (executando) {
            exibirMenu();
            int opcao = lerOpcao();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    criarTarefa();
                    break;
                case 2:
                    listarTarefas();
                    break;
                case 3:
                    atualizarTarefa();
                    break;
                case 4:
                    deletarTarefa();
                    break;
                case 5:
                    filtrarPorStatus();
                    break;
                case 6:
                    filtrarPorPrioridade();
                    break;
                case 0:
                    executando = false;
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- Sistema de Gerenciamento de Tarefas ---");
        System.out.println("1. Criar Tarefa");
        System.out.println("2. Listar Tarefas");
        System.out.println("3. Atualizar Tarefa");
        System.out.println("4. Deletar Tarefa");
        System.out.println("5. Filtrar por Status");
        System.out.println("6. Filtrar por Prioridade");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); 
                System.out.print("Escolha uma opção: ");
            }
        }
    }

    private static void criarTarefa() {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        Prioridade prioridade = lerPrioridade();
        LocalDate data = lerData();

        Tarefa tarefa = gerenciador.criarTarefa(titulo, descricao, prioridade, data);
        System.out.println("Tarefa criada com sucesso! ID: " + tarefa.getId());
    }

    private static void listarTarefas() {
        List<Tarefa> tarefas = gerenciador.listarTarefas();
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
        } else {
            System.out.println("\n--- Lista de Tarefas ---");
            for (Tarefa tarefa : tarefas) {
                System.out.println(tarefa);
            }
        }
    }

    private static void atualizarTarefa() {
        System.out.print("Digite o ID da tarefa para atualizar: ");
        int id = lerOpcao();
        scanner.nextLine(); 

        Tarefa tarefa = gerenciador.buscarTarefaPorId(id);
        if (tarefa == null) {
            System.out.println("Tarefa não encontrada.");
            return;
        }

        System.out.println("Digite os novos dados (deixe em branco para manter o atual):");

        System.out.print("Novo Título (" + tarefa.getTitulo() + "): ");
        String titulo = scanner.nextLine();
        if (titulo.isEmpty()) titulo = tarefa.getTitulo();

        System.out.print("Nova Descrição (" + tarefa.getDescricao() + "): ");
        String descricao = scanner.nextLine();
        if (descricao.isEmpty()) descricao = tarefa.getDescricao();

        Prioridade prioridade = lerPrioridade(true, tarefa.getPrioridade());
        Status status = lerStatus(true, tarefa.getStatus());
        LocalDate data = lerData(true, tarefa.getDataDeEntrega());

        boolean atualizado = gerenciador.atualizarTarefa(id, titulo, descricao, prioridade, status, data);
        if (atualizado) {
            System.out.println("Tarefa atualizada com sucesso.");
        }
    }

    private static void deletarTarefa() {
        System.out.print("Digite o ID da tarefa para deletar: ");
        int id = lerOpcao();
        scanner.nextLine(); 

        boolean deletado = gerenciador.deletarTarefa(id);
        if (deletado) {
            System.out.println("Tarefa deletada com sucesso.");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }

    private static void filtrarPorStatus() {
        Status status = lerStatus(false, null);
        List<Tarefa> tarefas = gerenciador.filtrarPorStatus(status);
        imprimirListaFiltrada(tarefas, "Status: " + status);
    }

    private static void filtrarPorPrioridade() {
        Prioridade prioridade = lerPrioridade(false, null);
        List<Tarefa> tarefas = gerenciador.filtrarPorPrioridade(prioridade);
        imprimirListaFiltrada(tarefas, "Prioridade: " + prioridade);
    }

    private static void imprimirListaFiltrada(List<Tarefa> tarefas, String criterio) {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada com o critério: " + criterio);
        } else {
            System.out.println("\n--- Tarefas Filtradas (" + criterio + ") ---");
            for (Tarefa tarefa : tarefas) {
                System.out.println(tarefa);
            }
        }
    }

    private static Prioridade lerPrioridade(boolean podePular, Prioridade valorAtual) {
        while (true) {
            System.out.print("Prioridade (ALTA, MEDIA, BAIXA): ");
            String input = scanner.nextLine().toUpperCase();
            if (podePular && input.isEmpty()) {
                return valorAtual;
            }
            try {
                return Prioridade.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Prioridade inválida. Tente novamente.");
            }
        }
    }

    private static Prioridade lerPrioridade() {
        return lerPrioridade(false, null);
    }

    private static Status lerStatus(boolean podePular, Status valorAtual) {
        while (true) {
            System.out.print("Status (PENDENTE, EM_ANDAMENTO, CONCLUIDA): ");
            String input = scanner.nextLine().toUpperCase();
            if (podePular && input.isEmpty()) {
                return valorAtual;
            }
            try {
                return Status.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Status inválido. Tente novamente.");
            }
        }
    }
    
    private static LocalDate lerData(boolean podePular, LocalDate valorAtual) {
        while (true) {
            System.out.print("Data de Entrega (dd/MM/yyyy): ");
            String input = scanner.nextLine();
            if (podePular && input.isEmpty()) {
                return valorAtual;
            }
            try {
                return LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de data inválido. Use dd/MM/yyyy.");
            }
        }
    }

    private static LocalDate lerData() {
        return lerData(false, null);
    }
}