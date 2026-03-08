/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea12;

import java.util.Scanner;

/**
 *
 * @author ADMINITRADOR 1
 */
public class TAREA12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // Crear matriz 3x4
        try (Scanner sc = new Scanner(System.in)) {

            // Crear matriz 3x4
            int[][] asientos = new int[3][4];

            // Pedir fila
            System.out.println("Ingrese fila (0 a 2): ");
            int f = sc.nextInt();

            // Pedir columna
            System.out.println("Ingrese columna (0 a 3): ");
            int c = sc.nextInt();

            // Reservar asiento
            asientos[f][c] = 1;

            // Mostrar estado de la sala
            System.out.println("\nEstado de la sala:");

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(asientos[i][j] + " ");
                }
                System.out.println(); // salto de línea
            }
        }
    }
}
