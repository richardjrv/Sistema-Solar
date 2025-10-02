
package com.mycompany.sistemasolar;


public class SistemaSolar {

    public static void main(String[] args) {
        System.out.println("Programa de sistema solar");
        //crear objeto
        Planetas objplaneta1 =  new Planetas();
        objplaneta1.nombre = "tierra";
        objplaneta1.cantidadSatelite = 4;
        objplaneta1.masa =5.8;
        objplaneta1.volumen= 2.1;
        objplaneta1.disMediaSol = 59988.3;
        
        //mostrar informacion 
        System.out.println("El nombre: "+objplaneta1.nombre);
        System.out.println("La cantidad satelite: "+objplaneta1.cantidadSatelite);
        System.out.println("La masa es: "+objplaneta1.masa);
        System.out.println("El volumen es: "+objplaneta1.volumen);
        System.out.println("La distancia media al sol "+objplaneta1.disMediaSol);
    }
}
