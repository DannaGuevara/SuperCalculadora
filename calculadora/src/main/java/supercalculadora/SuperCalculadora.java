package supercalculadora;

import java.util.Scanner;

/**
 * La classe SuperCalculadora proporciona mètodes per realitzar diverses
 * operacions matemàtiques bàsiques segons els requisits del mòdul.
 */
public class SuperCalculadora {

    /**
     * Retorna la suma dels primers n números positius (1 + 2 + ... + n).
     * @param n El límit superior de la suma.
     * @return La suma dels enters de 1 a n.
     */
    public int sumaPrimersNumeros(int n) {
        if (n <= 0) return 0;
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            suma += i;
        }
        return suma;
    }

    /**
     * Retorna el factorial de n (n!).
     * @param n El nombre per calcular el factorial.
     * @return El factorial de n.
     */
    public long calcularFactorial(int n) {
        if (n < 0) return 1;
        if (n == 0 || n == 1) return 1;
        
        long factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }

    /**
     * Retorna la suma dels quadrats dels primers n números (1² + 2² + ... + n²).
     * @param n El límit superior de la suma de quadrats.
     * @return La suma dels quadrats dels enters de 1 a n.
     */
    public long sumaQuadrats(int n) {
        if (n <= 0) return 0;
        long suma = 0;
        for (int i = 1; i <= n; i++) {
            // Assegurem la promoció a long abans de la suma
            suma += (long) i * i; 
        }
        return suma;
    }

    /**
     * Retorna la base elevada a l'exponent. Implementat fent sumes.
     * @param base El nombre base.
     * @param exponent L'exponent (no negatiu).
     * @return El resultat de base elevat a exponent.
     */
    public int calcularPotencia(int base, int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("L'exponent ha de ser no negatiu.");
        }
        if (exponent == 0) return 1;
        if (exponent == 1) return base;

        int resultatFinal = base;
        
        // Bucle extern per les (exponent - 1) multiplicacions restants
        for (int i = 2; i <= exponent; i++) { 
            int nouResultat = 0;
            // Simulem 'resultatFinal * base' sumant 'resultatFinal' 'base' vegades
            for (int j = 0; j < base; j++) {
                nouResultat += resultatFinal;
            }
            resultatFinal = nouResultat;
        }
        return resultatFinal;
    }

    /**
     * Retorna el nombre de dígits d'un enter.
     * @param n L'enter a analitzar.
     * @return El nombre de dígits de n.
     */
    public int nombreDigits(int n) {
        if (n == 0) return 1;
        int nombre = Math.abs(n);
        int comptador = 0;
        // Divisió successiva per 10
        while (nombre > 0) {
            nombre /= 10;
            comptador++;
        }
        return comptador;
    }

    /**
     * Retorna true si n és primer, false en cas contrari.
     * Comprovar divisibilitat entre 2 i n - 1.
     * @param n L'enter a comprovar.
     * @return true si n és primer, false en cas contrari.
     */
    public boolean esPrimer(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false; // Exclou parells

        // Comprovació de 3 fins a n - 1 (només senars)
        for (int i = 3; i < n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Retorna true si n és perfecte (la suma dels divisors, excepte ell mateix,
     * és igual a n).
     * @param n L'enter a comprovar.
     * @return true si n és perfecte, false en cas contrari.
     */
    public boolean esPerfecte(int n) {
        if (n <= 1) return false;
        int sumaDivisors = 0;
        // Trobem els divisors propis (fins a n/2)
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sumaDivisors += i;
            }
        }
        return sumaDivisors == n;
    }
    
    /**
     * Mostra el menú d'operacions de la SuperCalculadora per consola.
     */
    public void mostrarMenuConsola() {
        System.out.println("\n=============================");
        System.out.println(" Menú de SuperCalculadora");
        System.out.println("=============================");
        System.out.println("1- Suma dels primers n números (1 + ... + n)");
        System.out.println("2- Factorial d'un nombre (n!)");
        System.out.println("3- Suma dels quadrats dels primers n números (1² + ... + n²)");
        System.out.println("4- Potència d'un nombre (a^b) - Feta amb sumes");
        System.out.println("5- Nombre de dígits d'un enter");
        System.out.println("6- Comprovar si un nombre és primer");
        System.out.println("7- Comprovar si un nombre és perfecte");
        System.out.println("0- Sortir");
        System.out.println("-----------------------------");
        System.out.print("Introdueix la teva opció: ");
    }
}