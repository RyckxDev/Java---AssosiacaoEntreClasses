package br.edu.fatecpg.empresa.view;

import br.edu.fatecpg.empresa.model.Cliente;
import br.edu.fatecpg.empresa.model.Empresa;

public class Main {
    public static void main(String[] args) {

        Empresa emp = new Empresa("Fatec SA");

        System.out.println(emp.adicionarFuncionario("Ryan", "Dev Back-End", 4500.00));
        System.out.println(emp.adicionarFuncionario("Gabriel", "Dev Front-End", 4000.00));
        System.out.println(emp.adicionarFuncionario("Pedro", "DBA", 5000.00));

        Cliente c1 = new Cliente("Matheus", "matheus@email.com");
        Cliente c2 = new Cliente("Ana", "ana@email.com");
        System.out.println(emp.adicionarCliente(c1));
        System.out.println(emp.adicionarCliente(c2));

        // Teste 1: exibir funcionarios e clientes
        emp.exibirFuncionarios();
        emp.exibirClientes();

        // Teste 2: folha salarial
        emp.calcularFolhaSalarial();
    }
}