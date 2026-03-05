package com.mycompany.zoologico;
import java.util.Scanner;

public class Guia extends Funcionario {
    Scanner ler = new Scanner(System.in);
     public Guia() {
    }
    
    public Guia(String nome, int idade, int matricula, String cargo) {
        super(nome, idade, matricula, cargo);
    }

    public void realizarPasseio() {
        System.out.println("Passear com animais?");
        System.out.println("Digite 1 para sim e 2 para nao.");
        int resposta = ler.nextInt();
        ler.nextLine(); 
        switch (resposta) {
            case 1:
                System.out.println("Voce escolheu passear os animais!");
                escolherAnimalPasseio();
                break;
            case 2:
                System.out.println("Voce escolheu nao passear animais.");
                break;
            default:
                System.out.println("Nao existe essa opçao");
        }
    }

    public void escolherAnimalPasseio() {
        System.out.println("\nCom qual animal voce quer fazer o passeio?");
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
                System.out.println(super.getNome() + " esta fazendo passeio com o LEAO Simba!");
                System.out.println("Mostrando o rei da selva para os visitantes...");
                System.out.println("Simba esta rugindo!");
                break;
            case 2:
                System.out.println(super.getNome() + " esta fazendo passeio com o MACACO Cesar!");
                System.out.println("Cesar esta pulando nas arvores...");
                System.out.println("As crianças estao com medo!");
                break;
            case 3:
                System.out.println(super.getNome() + " esta fazendo passeio com o PAPAGAIO Louro!");
                System.out.println("Louro esta no ombro do guia...");
                System.out.println("Ele está repetindo tudo que ouve!");
                break;
            case 4:
                System.out.println(super.getNome() + " esta fazendo passeio com o PAVAO Blue!");
                System.out.println("Blue esta mostrando suas penas coloridas...");
                System.out.println("Todos estao tirando fotos!");
                break;
            case 5:
                System.out.println(super.getNome() + " esta mostrando o BETA Betinha jr de aquiraz!");
                System.out.println("Explicando sobre peixes de aquario...");
                System.out.println("Betinha está nadando elegantemente!");
                break;
            case 6:
                System.out.println(super.getNome() + " está mostrando a TILAPIA Tilapio!");
                System.out.println("Falando sobre peixes de agua doce...");
                System.out.println("Tilapio está se exibindo no lago!");
                break;
            default:
                System.out.println("Animal nao encontrado!");
        }
    }
}