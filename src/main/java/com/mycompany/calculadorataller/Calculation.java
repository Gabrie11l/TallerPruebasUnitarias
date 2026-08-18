/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculadorataller;

/**
 *
 * @author alexa
 */
public class Calculation {

    public static int findMax(int arr[]) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo ni estar vacío.");
        }

        int max = arr[0]; 

        for (int i = 1; i < arr.length; i++) { 
            if (arr[i] > max) {
                max = arr[i]; 
            }
        } 
        return max; 
    }
}

