package br.edu.fatecpg.empresa.model;

public class Empresa {
    private String nome;
    private Funcionario[] funcionarios;
    private Cliente[] clientes;
    private int totalFuncionarios;
    private int totalClientes;

    public Empresa(String nome) {
        this.nome = nome;
        this.funcionarios = new Funcionario[5];
        this.clientes = new Cliente[10];
        this.totalFuncionarios = 0;
        this.totalClientes = 0;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String adicionarFuncionario(String nome, String cargo, double salario) {
        if (totalFuncionarios >= 5) {
            return "Limite de funcionarios atingido";
        }
        funcionarios[totalFuncionarios] = new Funcionario(nome, cargo, salario);
        totalFuncionarios++;
        return "Funcionario adicionado";
    }

    public String adicionarCliente(Cliente c) {
        if (totalClientes >= 10) {
            return "Limite de clientes atingido";
        }
        clientes[totalClientes] = c;
        totalClientes++;
        return "Cliente adicionado";
    }

    public void exibirFuncionarios() {
        System.out.println("=== Funcionarios de " + nome + " ===");
        for (int i = 0; i < totalFuncionarios; i++) {
            System.out.println(funcionarios[i].exibirInformacoes());
        }
    }

    public void exibirClientes() {
        System.out.println("=== Clientes de " + nome + " ===");
        for (int i = 0; i < totalClientes; i++) {
            System.out.println(clientes[i].exibirInformacoes());
        }
    }

    public double calcularFolhaSalarial() {
        double total = 0;
        for (int i = 0; i < totalFuncionarios; i++) {
            total += funcionarios[i].getSalario();
        }
        System.out.println("Folha salarial de " + nome + ": R$" + total);
        return total;
    }
}