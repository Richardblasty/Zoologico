package com.mycompany.zoologico;

public class Peixe extends Animal {

    public Peixe() {
    }
    
    public Peixe(String nome, String especie, int numeroDePatas) {
        super(nome, especie, numeroDePatas);
    }
    
    @Override
    public void emitirSom(){
        System.out.println("O peixe " + getNome() + " esta fazendo bolhas: glub glub!");
    }
    
    @Override
    public void mover(){
        System.out.println("O peixe " + getNome() + " esta se movendo na agua");
    }
    
    public void nadar(){
        System.out.println("O peixe " + getNome() + " esta nadando na agua");
    }
    
    @Override
    public void mostrarInfo(){
        System.out.println("=== PEIXE ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Especie: " + getEspecie());
        System.out.println("Numero de patas: " + getNumeroDePatas()+ "Por conta que ele e um peixe");
    }
}