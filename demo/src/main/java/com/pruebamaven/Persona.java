package com.pruebamaven;
/**
 * La tipica clase persona de todo el cuatrimestre
 * @author Ruben
 */
public class Persona {
    private double peso;
    private int altura;
    private String nombre;
    /**
     * 
     * @param peso el peso en kg
     * @param altura 
     * @param nombre
     */
    public Persona(double peso, int altura, String nombre){
        this.peso=peso;
        this.altura=altura;
        this.nombre=nombre;
    }
    public static Persona fromString(String string){
        String []partes= string.split(",");
        if(partes.length!=3){
          throw new IllegalArgumentException("cadena no valida");
        }
        try{
            double peso=Double.parseDouble(partes[0].trim());
            int altura=Integer.parseInt(partes[1].trim());
            return new Persona(peso, altura, partes[2]);
        }catch(Exception e){
            throw new IllegalArgumentException("no se ha podido xd");
        }

    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(int altura) {
        this.altura = altura;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
}
