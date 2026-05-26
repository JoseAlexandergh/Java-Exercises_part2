/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.emply.part2_ejercicio_1;

/**
 *
 * @author breaa
 */
public class Part2_Ejercicio_1 {

    public static void main(String[] args) {

        int[] numeros = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50};

        int suma = 0;
        double promedio;

        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        promedio = (double) suma / numeros.length;

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);

    }
}
