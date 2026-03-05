package com.mycompany.zoologico;

public class Visitante extends Pessoa {
    private boolean socio;
    private String ingresso;

    public Visitante(String nome, int idade, String ingresso) {
        super(nome, idade);
        this.ingresso = ingresso;
        this.socio = false;
    }
    
    public Visitante(String nome, int idade, String ingresso, boolean socio) {
        super(nome, idade);
        this.ingresso = ingresso;
        this.socio = socio;
    }
    
    public boolean isSocio() {
        return socio;
    }

    public void setSocio(boolean socio) {
        this.socio = socio;
    }

    public String getIngresso() {
        return ingresso;
    }

    public void setIngresso(String ingresso) {
        this.ingresso = ingresso;
    }
    
    // Método adicional
    public void mostrarInfoVisitante() {
        System.out.println("=== VISITANTE ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Idade: " + getIdade());
        System.out.println("Ingresso: " + ingresso);
        System.out.println("Socio: " + (socio ? "Sim" : "Nao"));
    }
}