/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject14;

/**
 *
 * @author user
 */
import java.util.Scanner;
public class Mavenproject14 {
     public static int calcularTotal(int precio, int cantidad) {
        return precio * cantidad;
    }
    public static void main(String[] args) {
      Scanner input = new Scanner (System.in);
      String larazadelcaballo;
      String nombre;
      int valordelcaballo;
      int cantidad;
      
      System.out.print("Ingrese la raza del caballo:");
      larazadelcaballo = input.nextLine();
      
      System.out.print("Ingrese el nombre el caballo:");
      nombre = input.nextLine();
      
      System.out.print("Ingrese la cantidad de caballo que va a comprar:");
      cantidad = Integer.parseInt(input.nextLine()); 
      
      
      System.out.print("Ingrese el valor del caballo:");
      valordelcaballo = Integer.parseInt(input.nextLine());
       int resultado = calcularTotal(valordelcaballo, cantidad);

       
      System.out.println(" La raza del caballo es:"+ larazadelcaballo);
      System.out.println(" El valor del caballo es:"+valordelcaballo );
      System.out.println(" L a cantidad de caballos que va a comprar es :"+ cantidad);
      System.out.println(" El nombre del caballo es : "+ nombre );
      System.out.println(" El total de la compra es:"+resultado);
      
      
    }
}
