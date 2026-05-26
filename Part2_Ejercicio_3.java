/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.emply.part2_ejercicio_3;

/**
 *
 * @author breaa
 */
public class Part2_Ejercicio_3 {

    public static void main(String[] args) {

        int[] numeros = {10, 13, 20, 7, 25, 30, 9, 12, 15, 5};

        int divisor = 5;

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] % divisor == 0) {
                System.out.println(numeros[i] + " es multiplo");
            }
        }
    }
}
