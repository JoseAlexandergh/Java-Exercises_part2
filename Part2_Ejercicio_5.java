/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.emply.part2_ejercicio_5;

/**
 *
 * @author breaa
 */
public class Part2_Ejercicio_5 {

    public static void main(String[] args) {

        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int numero = 2;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(matriz[i][j] * numero + " ");
            }

            System.out.println();
        }

//Suma de matrices
        int[][] A = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] B = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        int[][] suma = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                suma[i][j] = A[i][j] + B[i][j];

                System.out.print(suma[i][j] + " ");
            }

            System.out.println();
        }

//Producto de matrices
        int[][] C = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] D = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        int[][] resultado = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                for (int k = 0; k < 3; k++) {

                    resultado[i][j] += C[i][k] * D[k][j];
                }
            }
        }

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(resultado[i][j] + " ");
            }

            System.out.println();
        }

    }
}
