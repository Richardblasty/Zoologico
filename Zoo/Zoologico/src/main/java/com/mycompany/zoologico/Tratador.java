package com.mycompany.zoologico;
import java.util.Scanner;

public class Tratador extends Funcionario {
    Scanner ler = new Scanner(System.in);
    

    public Tratador() {
    }
    
    public Tratador(String nome, int idade, int matricula, String cargo) {
        super(nome, idade, matricula, cargo);
    }
    
    public void alimentarAnimais() {
        System.out.println("Alimentar animais?");
        System.out.println("Digite 1 para sim e 2 para nao.");
        int resposta = ler.nextInt();
        ler.nextLine();
        switch (resposta) {
            case 1:
                System.out.println("Voce escolheu alimentar os animais!");
                escolherAnimalAlimentar();
                break;
            case 2:
                System.out.println("Voce escolheu nao alimentar animais.");
                break;
            default:
                System.out.println("Nao existe essa opcao");
        }
    }
    
    public void escolherAnimalAlimentar() {
        System.out.println("\nQual animal voce quer alimentar?");
        System.out.println("1 - LEAO");
        System.out.println("2 - MACACO");
        System.out.println("3 - PAPAGAIO");
        System.out.println("4 - PAVAO");
        System.out.println("5 - BETA");
        System.out.println("6 - TILAPIA");
        System.out.print("Escolha: ");
        
        int animal = ler.nextInt();
        ler.nextLine();
        
        switch (animal) {
            case 1:
                System.out.println(super.getNome() + " esta alimentando o LEAO Simba!");
                System.out.println("Preparando carne...");
                System.out.println("Simba esta comendo feliz!");
                break;
            case 2:
                System.out.println(super.getNome() + " esta alimentando o MACACO Cesar!");
                System.out.println("Servindo bananas...");
                System.out.println("Cesar esta pulando de felicidade!");
                break;
            case 3:
                System.out.println(super.getNome() + " esta alimentando o PAPAGAIO Louro!");
                System.out.println("Oferecendo sementes...");
                System.out.println("Louro esta cantando: Obrigado!");
                break;
            case 4:
                System.out.println(super.getNome() + " esta alimentando o PAVAO Blue!");
                System.out.println("Colocando graos...");
                System.out.println("Blue abriu sua cauda linda!");
                break;
            case 5:
                System.out.println(super.getNome() + " esta alimentando o BETA Betinha jr de aquiraz!");
                System.out.println("Colocando racao no aquario...");
                System.out.println("Betinha esta fazendo bolhas de felicidade!");
                break;
            case 6:
                System.out.println(super.getNome() + " esta  alimentando a TILAPIA Tilapio!");
                System.out.println("Alimentando no lago...");
                System.out.println("Tilapio esta nadando contente!");
                break;
            default:
                System.out.println("Animal nao encontrado!");
        }
    }
}