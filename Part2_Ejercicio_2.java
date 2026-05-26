/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.emply.part2_ejercicio_2;

/**
 *
 * @author breaa
 */
public class Part2_Ejercicio_2 {

    public static void main(String[] args) {

        int[] numeros = {8, 2, 15, 1, 20, 7, 30, 4, 9, 12};

        int menor = numeros[0];
        int mayor = numeros[0];

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] < menor) {
                menor = numeros[i];
            }

            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        System.out.println("Menor: " + menor);
        System.out.println("Mayor: " + mayor);
    }
}
