/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package CalculadoraTaller;

import com.mycompany.calculadorataller.Calculation;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculationTest {

    // Caso de prueba 1
    @Test
    public void testFindMax1() {
        assertEquals(15, Calculation.findMax(new int[]{-8, 15, 0, -20, 7}));
    }

    // Caso de prueba 2
    @Test
    public void testFindMax2() {
        assertEquals(20, Calculation.findMax(new int[]{20, -5, 3, -8, 10}));
    }

    // Caso de prueba 3
    @Test
    public void testFindMax3() {
        assertEquals(20, Calculation.findMax(new int[]{20, -5, 3, -8, 10}));
    }
}