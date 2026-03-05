
package com.mycompany.zoologico;
import java.util.Scanner;
public class Limpeza extends Funcionario {
      public Limpeza() {
    }
    
    public Limpeza(String nome, int idade, int matricula, String cargo) {
        super(nome, idade, matricula, cargo);
    }
  Scanner ler = new Scanner(System.in);
     public void limparEspacos() {
        System.out.println("Limpar espaços?");
        System.out.println("Digite 1 para sim e 2 para nao.");
        int resposta = ler.nextInt();
        ler.nextLine();
        switch (resposta) {
            case 1:
                System.out.println("Voce escolheu limpar espaços!");
                break;
            case 2:
                System.out.println("Voce escolheu nao limpar espaços.");
                break;
            default:
                System.out.println("Nao existe essa opcao");
        }
    }
    
    
}
