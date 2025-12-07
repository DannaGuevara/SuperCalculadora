package supercalculadora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SuperCalculadoraTest {

    private final SuperCalculadora calc = new SuperCalculadora();

    // -- 1. Suma Primers Numeros --
    @Test
    void testSumaPrimersNumeros() {
        assertEquals(0, calc.sumaPrimersNumeros(0), "Cas 0");
        assertEquals(1, calc.sumaPrimersNumeros(1), "Cas base 1");
        assertEquals(55, calc.sumaPrimersNumeros(10), "Cas normal 10");
        assertEquals(0, calc.sumaPrimersNumeros(-5), "Cas negatiu");
    }

    // -- 2. Factorial --
    @Test
    void testCalcularFactorial() {
        assertEquals(1, calc.calcularFactorial(0), "Cas límit 0!");
        assertEquals(1, calc.calcularFactorial(1), "Cas base 1!");
        assertEquals(720, calc.calcularFactorial(6), "Cas normal 6!");
        assertEquals(1, calc.calcularFactorial(-1), "Cas negatiu");
    }
    
    // -- 3. Suma Quadrats --
    @Test
    void testSumaQuadrats() {
        assertEquals(0, calc.sumaQuadrats(0), "Cas 0");
        assertEquals(1, calc.sumaQuadrats(1), "Cas 1 (1^2)");
        assertEquals(30, calc.sumaQuadrats(4), "Cas 4 (1+4+9+16)"); // 1+4+9+16 = 30
        assertEquals(385, calc.sumaQuadrats(10), "Cas normal 10");
    }
    
    // -- 4. Potència (amb sumes) --
    @Test
    void testCalcularPotencia() {
        assertEquals(1, calc.calcularPotencia(5, 0), "Cas exponent 0");
        assertEquals(5, calc.calcularPotencia(5, 1), "Cas exponent 1");
        assertEquals(25, calc.calcularPotencia(5, 2), "Cas 5^2");
        assertEquals(8, calc.calcularPotencia(2, 3), "Cas 2^3");
        
        // Casos límit / excepció
        assertThrows(IllegalArgumentException.class, () -> calc.calcularPotencia(2, -1), 
                     "Ha de llançar excepció amb exponent negatiu.");
    }

    // -- 5. Nombre Dígits --
    @Test
    void testNombreDigits() {
        assertEquals(1, calc.nombreDigits(0), "Cas 0");
        assertEquals(1, calc.nombreDigits(5), "Cas 1 dígit");
        assertEquals(3, calc.nombreDigits(123), "Cas 3 dígits");
        assertEquals(4, calc.nombreDigits(-9876), "Cas negatiu");
    }
    
    // -- 6. És Primer --
    @Test
    void testEsPrimer() {
        assertFalse(calc.esPrimer(1), "1 no és primer");
        assertTrue(calc.esPrimer(2), "2 és primer");
        assertTrue(calc.esPrimer(3), "3 és primer");
        assertFalse(calc.esPrimer(4), "4 no és primer");
        assertTrue(calc.esPrimer(17), "17 és primer");
        assertFalse(calc.esPrimer(9), "9 no és primer");
    }

    // -- 7. És Perfecte --
    @Test
    void testEsPerfecte() {
        assertFalse(calc.esPerfecte(1), "1 no és perfecte");
        assertTrue(calc.esPerfecte(6), "6 és perfecte (1+2+3)");
        assertFalse(calc.esPerfecte(10), "10 no és perfecte (1+2+5=8)");
        assertTrue(calc.esPerfecte(28), "28 és perfecte (1+2+4+7+14)");
        assertFalse(calc.esPerfecte(27), "27 no és perfecte");
    }
}