/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.pkg3.casa;

import java.util.Scanner;

/**
 *
 * @author Paul Granados
 */
public class ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector=new Scanner(System.in);
      int i, n;
        String pregunta;
        int[] num = new int[9];
        System.out.println("Ingrese 8 numero");
        for(i=0;i<8;i++){
            System.out.println("Ingrese el numero: "+i);
            num[i]=lector.nextInt();  
        }
        do{
            System.out.println("Que nota desea consultar? ");
            n=lector.nextInt();
            System.out.println("La nota en la pocision "+n+" es "+num[n-1]);  
             System.out.println("¿Desea consultar otra pocision? (SI/NO)");
            pregunta = lector.next().toUpperCase();

        } while (pregunta.equals("SI"));
    }
}
   
  

