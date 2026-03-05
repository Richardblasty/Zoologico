package com.mycompany.zoologico;

public class Mamifero extends Animal {

    public Mamifero() {
    }
    
    public Mamifero(String nome, String especie, int numeroDePatas) {
        super(nome, especie, numeroDePatas);
    }
    
    @Override
    public void emitirSom(){
        System.out.println("O mamifero " + getNome() + " esta rugindo");
    }
    
    @Override
    public void mover(){
        System.out.println("O mamifero " + getNome() + " esta correndo com " + getNumeroDePatas() + " patas");
    }
    
    public void amamentar(){
        System.out.println("O mamifero " + getNome() + " esta amamentando seus filhotes");
    }
    
    @Override
    public void mostrarInfo(){
        System.out.println("=== MAMÍFERO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Especie: " + getEspecie());
        System.out.println("Numero de patas: " + getNumeroDePatas());
    }
}