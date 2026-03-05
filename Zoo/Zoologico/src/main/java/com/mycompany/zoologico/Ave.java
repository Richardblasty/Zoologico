package com.mycompany.zoologico;

public class Ave extends Animal {
    private double tamanhoAsas;
    private boolean podeVoar;
    public Ave() {
    }
    
    public Ave(String nome, String especie, int numeroDePatas, boolean podeVoar) {
        super(nome, especie, numeroDePatas);

        this.podeVoar = podeVoar;
    }
    

    public boolean isPodeVoar() {
        return podeVoar;
    }

    public void setPodeVoar(boolean podeVoar) {
        this.podeVoar = podeVoar;
    }
    
    @Override
    public void emitirSom(){
        System.out.println("A ave " + getNome() + " esta cantando!");
    }
    
    @Override
    public void mover(){
        System.out.println("A ave " + getNome() + " esta andando com " + getNumeroDePatas() + " patas");
    }
    
    @Override
    public void mostrarInfo(){
        System.out.println("=== AVE ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Especie: " + getEspecie());
        System.out.println("Numero de patas: " + getNumeroDePatas());
        System.out.println("Pode voar: sim");
    }
}