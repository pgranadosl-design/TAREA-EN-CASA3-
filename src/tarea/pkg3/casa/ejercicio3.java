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
public class ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector = new Scanner(System.in);
        int[] numeros = new int[6];
        int i;
        String pregunta;

        do {
            System.out.println("Ingrese 6 números:");
            for (i = 0; i < 6; i++) {
                numeros[i] = lector.nextInt();
            }

            System.out.println("Los números en orden inverso son:");
            for (i = 5; i >= 0; i--) {
                System.out.println("Posición " + (i + 1) + ": " + numeros[i]);
            }

            System.out.println("¿Desea ingresar otros 6 números? (SI/NO)");
            pregunta = lector.next().toUpperCase();

        } while (pregunta.equals("SI"));
    }
}


