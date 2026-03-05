package com.mycompany.zoologico;

public class Animal {
     String nome;
     String especie;
     int numeroDePatas;
    
                                        
    public Animal() {
    }
    
    public Animal(String nome, String especie, int numeroDePatas) {
        this.nome = nome;
        this.especie = especie;
        this.numeroDePatas = numeroDePatas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getNumeroDePatas() {
        return numeroDePatas;
    }

    public void setNumeroDePatas(int numeroDePatas) {
        this.numeroDePatas = numeroDePatas;
    }
    
    public void emitirSom(){
        System.out.println("O animal esta emitindo um som");
    }
    
    public void mover(){
        System.out.println("O animal esta se movendo");
    }
    
    public void mostrarInfo(){
        System.out.println("Nome: " + nome);
        System.out.println("Especie: " + especie);
        System.out.println("Numero de patas: " + numeroDePatas);
    }
}