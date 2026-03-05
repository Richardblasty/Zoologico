package com.mycompany.zoologico;
import java.util.Scanner;

public class Funcionario extends Pessoa {
    Scanner ler = new Scanner(System.in);
    private int matricula;
    private String cargo;

    public Funcionario() {
    }
    
    public Funcionario(String nome, int idade, int matricula, String cargo) {
        super(nome, idade);
        this.matricula = matricula;
        this.cargo = cargo;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo.toUpperCase();  
    }
  
    public void cadastrarFuncionario(Scanner ler) {
        System.out.print("Digite o nome: ");
        String nome = ler.nextLine();
        setNome(nome);  
        
        System.out.print("Digite a matricula: ");
        int matricula = ler.nextInt();
        ler.nextLine();
        setMatricula(matricula);
        
        System.out.println("Cadastro realizado!");
    }
    
    public void mostrarInformacoes() {
        System.out.println("\n=== INFORMACOES DO FUNCIONARIO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Cargo: " + cargo);
        System.out.println("Matricula: " + matricula);
    }
    
    public void trabalhar() {
        if ("TRATADOR".equals(cargo)) {
            if (this instanceof Tratador) {
                ((Tratador) this).alimentarAnimais();
            }
        } else if ("GUIA".equals(cargo)) {
            if (this instanceof Guia) {
                ((Guia) this).realizarPasseio();
            }
        } else if ("LIMPEZA".equals(cargo)) {
            if (this instanceof Limpeza) {
                ((Limpeza) this).limparEspacos();
            }
        } else {
            System.out.println("Cargo nao reconhecido.");
        }
    }
}