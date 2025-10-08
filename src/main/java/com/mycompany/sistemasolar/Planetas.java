
package com.mycompany.sistemasolar;


public class Planetas {
    
    //atributos
    public String nombre;
    public  int cantidadSatelite;
    public double masa;
    public double volumen;
    public double disMediaSol;
    public double diametro;
    public TipoPlaneta tipoPlaneta;
    
    //metodos
    public void imprimirAtributos(){
        System.out.println("Mostrar informacion ");
        System.out.println("su nombre "+nombre);
        System.out.println("cantidad de satelite "+cantidadSatelite);
        System.out.println("su volumen es "+volumen);
        System.out.println("la distancia media al sol es "+disMediaSol);
        System.out.println("su diametro es"+diametro);
    }
    public double calcularDensidad(){
        return masa / volumen;
    }
    public boolean exterior(){
        return false;
    }
    public void imprimirDensidad(){
        System.out.println("Mostrar densidad");
        System.out.println("");
    }
}
