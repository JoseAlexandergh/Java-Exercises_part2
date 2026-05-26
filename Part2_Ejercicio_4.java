/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.emply.part2_ejercicio_4;

/**
 *
 * @author breaa
 */
public class Part2_Ejercicio_4 {

    public static void main(String[] args) {

        int[] numeros = {5, 8, 12, 20, 7, 15, 30, 9, 2, 1};

        int buscar = 12;

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] == buscar) {
                System.out.println("Hallado en posicion: " + i);
            }
        }
    }
}
