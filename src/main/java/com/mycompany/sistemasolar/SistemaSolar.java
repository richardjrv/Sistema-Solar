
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
        System.out.println("La distancia media al sol: "+objplaneta1.disMediaSol);
        
        System.out.println(" ");
        //crear objeto
        Planetas objplaneta2 =  new Planetas();
        objplaneta2.nombre = "jupiter";
        objplaneta2.cantidadSatelite = 3;
        objplaneta2.masa =66.5;
        objplaneta2.volumen= 9.1;
        objplaneta2.disMediaSol = 5998.3;
        
        //mostrar informacion 
        System.out.println("El nombre: "+objplaneta2.nombre);
        System.out.println("La cantidad satelite: "+objplaneta2.cantidadSatelite);
        System.out.println("La masa es: "+objplaneta2.masa);
        System.out.println("El volumen es: "+objplaneta2.volumen);
        System.out.println("La distancia media al sol: "+objplaneta2.disMediaSol);
    }
}
