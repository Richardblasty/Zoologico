package com.mycompany.zoologico;
import java.util.Scanner;

public class Pessoa {
    private String nome;
    private int idade;
    
    public Pessoa() {
    }
    
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
    
    public void apresentar(){
        Scanner ler = new Scanner(System.in);
        System.out.println("Qual é o seu nome?");
        nome = ler.nextLine();
        System.out.println("Qual a sua idade?");
        idade = ler.nextInt();
        System.out.println("Seu nome é "+nome);
        System.out.println("Sua idade é "+idade);
    }
}