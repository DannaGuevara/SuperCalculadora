package supercalculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SuperCalculadora calculadora = new SuperCalculadora();
        int opcio = -1;

        do {
            try {
                calculadora.mostrarMenuConsola();
                opcio = scanner.nextInt();
                
                int n1, n2; // Variables per a lectura genèrica

                switch (opcio) {
                    case 1: // Suma dels primers n números
                        System.out.print("Introdueix n: ");
                        n1 = scanner.nextInt();
                        System.out.println("➡️ Resultat: Suma(1 a " + n1 + ") = " 
                                + calculadora.sumaPrimersNumeros(n1));
                        break;
                    case 2: // Factorial
                        System.out.print("Introdueix n (Factorial): ");
                        n1 = scanner.nextInt();
                        System.out.println("➡️ Resultat: " + n1 + "! = " 
                                + calculadora.calcularFactorial(n1));
                        break;
                    case 3: // Suma de quadrats
                        System.out.print("Introdueix n (Suma de Quadrats): ");
                        n1 = scanner.nextInt();
                        System.out.println("➡️ Resultat: Suma Quadrats(1 a " + n1 + ") = " 
                                + calculadora.sumaQuadrats(n1));
                        break;
                    case 4: // Potència (amb sumes)
                        System.out.print("Introdueix la base: ");
                        n1 = scanner.nextInt();
                        System.out.print("Introdueix l'exponent (>= 0): ");
                        n2 = scanner.nextInt();
                        System.out.println("➡️ Resultat: " + n1 + "^" + n2 + " = " 
                                + calculadora.calcularPotencia(n1, n2));
                        break;
                    case 5: // Nombre de dígits
                        System.out.print("Introdueix un nombre enter: ");
                        n1 = scanner.nextInt();
                        System.out.println("➡️ Resultat: " + calculadora.nombreDigits(n1) + " dígits.");
                        break;
                    case 6: // És primer
                        System.out.print("Introdueix n (Primer?): ");
                        n1 = scanner.nextInt();
                        System.out.println("➡️ Resultat: " + n1 + (calculadora.esPrimer(n1) ? " és" : " NO és") + " primer.");
                        break;
                    case 7: // És perfecte
                        System.out.print("Introdueix n (Perfecte?): ");
                        n1 = scanner.nextInt();
                        System.out.println("➡️ Resultat: " + n1 + (calculadora.esPerfecte(n1) ? " és" : " NO és") + " perfecte.");
                        break;
                    case 0:
                        System.out.println("\n👋 Sortint de la SuperCalculadora. Fins aviat!");
                        break;
                    default:
                        System.out.println("❌ Opció no vàlida. Si us plau, tria una opció del menú (0-7).");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("\n❌ Error: Has d'introduir un número enter vàlid. Torna a intentar-ho.");
                scanner.next(); // Neteja l'entrada invàlida
                opcio = -1;
            } catch (IllegalArgumentException e) {
                System.out.println("\n❌ Error en el càlcul: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n❌ S'ha produït un error inesperat.");
            }

        } while (opcio != 0);

        
    }
}