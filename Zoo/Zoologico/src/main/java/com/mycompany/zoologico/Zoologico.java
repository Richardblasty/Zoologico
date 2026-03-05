package com.mycompany.zoologico;
import java.util.Scanner;

public class Zoologico {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        
        Mamifero leao = new Mamifero();
        leao.nome = "Simba";
        leao.especie = "Leao";
        leao.numeroDePatas = 4;
        
        Mamifero macaco = new Mamifero();
        macaco.nome = "Cesar";
        macaco.especie = "Macaco";
        macaco.numeroDePatas = 2;
        
        Ave papagaio = new Ave();
        papagaio.nome = "Louro";
        papagaio.especie = "Papagaio";
        papagaio.numeroDePatas = 2;
        
        Ave pavao = new Ave();
        pavao.nome = "Blue";
        pavao.especie = "Pavao";
        pavao.numeroDePatas = 2;

        
        Peixe beta = new Peixe();
        beta.nome = "Betinha jr de aquiraz";
        beta.especie = "Beta";
        beta.numeroDePatas = 0;
        
        Peixe tilapia = new Peixe();
        tilapia.nome = "Tilapio";
        tilapia.especie = "Tilapia";
        tilapia.numeroDePatas = 0;

        
        do {
            System.out.println("\n=== SISTEMA DO ZOOLOGICO ===");
            System.out.println("1 - FUNCIONARIOS");
            System.out.println("2 - ANIMAIS"); 
            System.out.println("3 - SAIR");
            System.out.print("Escolha: ");
            
            String opcao = ler.nextLine().toUpperCase();
            
            switch (opcao) {
                case "1":
                case "FUNCIONARIOS":
                    menuFuncionarios(ler);
                    break;
                    
                case "2":
                case "ANIMAIS":
                    menuAnimais(ler, leao, macaco, papagaio, pavao, beta, tilapia);
                    break;
                    
                case "3":
                case "SAIR":
                    System.out.println("Saindo do sistema...");
                    return;  
                    
                default:
                    System.out.println("Opção invalida!");
                    break;
            }
        } while(true);
    }
    
    public static void menuFuncionarios(Scanner ler) {
        do {
            System.out.println("\n=== MENU FUNCIONARIOS ===");
            System.out.println("Qual funcionario voce quer cadastrar?");
            System.out.println("1 - TRATADOR");
            System.out.println("2 - GUIA"); 
            System.out.println("3 - LIMPEZA");
            System.out.println("4 - VOLTAR");
            System.out.print("Escolha: ");
            
            String resposta = ler.nextLine().toUpperCase();
            
            switch (resposta) {
                case "1":
                case "TRATADOR":
                    Tratador t = new Tratador();
                    t.cadastrarFuncionario(ler);
                    t.setCargo("TRATADOR");
                    t.mostrarInformacoes();
                    t.alimentarAnimais();
                    break;
                    
                case "2":
                case "GUIA":
                    Guia g = new Guia();
                    g.cadastrarFuncionario(ler);
                    g.setCargo("GUIA");
                    g.mostrarInformacoes();
                    g.realizarPasseio();
                    break;
                    
                case "3":
                case "LIMPEZA":
                    Limpeza l = new Limpeza();
                    l.cadastrarFuncionario(ler);
                    l.setCargo("LIMPEZA");
                    l.mostrarInformacoes();
                    l.limparEspacos();
                    break;  
                    
                case "4":
                case "VOLTAR":
                    return;
                    
                default:
                    System.out.println("Opçao invalida!");
                    break;
            }
        } while(true);
    }
    
    public static void menuAnimais(Scanner ler, Mamifero leao, Mamifero macaco, Ave papagaio, Ave pavao, Peixe beta, Peixe tilapia) {
        do {
            System.out.println("\n=== MENU ANIMAIS ===");
            System.out.println("Qual animal voce quer ver?");
            System.out.println("1 - LEAO");
            System.out.println("2 - MACACO");
            System.out.println("3 - PAPAGAIO"); 
            System.out.println("4 - PAVAO"); 
            System.out.println("5 - BETA");
            System.out.println("6 - TILAPIA"); 
            System.out.println("0 - VOLTAR");
            System.out.print("Escolha: ");
            
            String resposta = ler.nextLine().toUpperCase();
            
            switch (resposta) {
                case "1":
                case "LEAO":
                    System.out.println("\n--- LEAO ---");
                    leao.mostrarInfo();
                    leao.emitirSom();
                    leao.mover();
                    leao.amamentar();
                    break;
                    
                case "2":
                case "MACACO":
                    System.out.println("\n--- MACACO ---");
                    macaco.mostrarInfo();
                    macaco.emitirSom();
                    macaco.mover();
                    macaco.amamentar();
                    break;
                    
                case "3":
                case "PAPAGAIO":
                    System.out.println("\n--- PAPAGAIO ---");
                    papagaio.mostrarInfo();
                    papagaio.emitirSom();
                    papagaio.mover();
                    papagaio.setPodeVoar(true);
                    break;
                    
                case "4":
                case "PAVAO":
                    System.out.println("\n--- PAVAO ---");
                    pavao.mostrarInfo();
                    pavao.emitirSom();
                    pavao.mover();
                    pavao.setPodeVoar(true);
                    break;
                    
                case "5":
                case "BETA":
                    System.out.println("\n--- PEIXE BETA ---");
                    beta.mostrarInfo();
                    beta.emitirSom();
                    beta.mover();
                    beta.nadar();
                    break;  
                    
                case "6":
                case "TILAPIA":
                    System.out.println("\n--- TILAPIA ---");
                    tilapia.mostrarInfo();
                    tilapia.emitirSom();
                    tilapia.mover();
                    tilapia.nadar();
                    break;
                    
                case "0":
                case "VOLTAR":
                    return;
                    
                default:
                    System.out.println("Opçao invalida!");
                    break;
            }
        } while(true);
    }
}