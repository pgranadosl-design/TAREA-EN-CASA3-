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
public class ejercicio4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector = new Scanner(System.in);
        int[] numeros = new int[10];
        int i, pares, impares;
        String pregunta;

        do {
            pares = 0;
            impares = 0;

            System.out.println("Ingrese 10 números:");
            for (i = 0; i < 10; i++) {
                numeros[i] = lector.nextInt();
                if (numeros[i] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }

            System.out.println("Cantidad de pares: " + pares);
            System.out.println("Cantidad de impares: " + impares);
            
            System.out.println("\nLista de numeros pares:");
            for (i = 0; i < 10; i++) {
                if (numeros[i] % 2 == 0) {
                    System.out.print(numeros[i] + " ");
                }
            }

            System.out.println("\nLista de numeros impares:");
            for (i = 0; i < 10; i++) {
                if (numeros[i] % 2 != 0) {
                    System.out.print(numeros[i] + " ");
                }
            }
            System.out.println("\n");

            System.out.println("¿Desea ingresar otros 10 números? (SI/NO)");
            pregunta = lector.next().toUpperCase();

        } while (pregunta.equals("SI"));
    }
}

