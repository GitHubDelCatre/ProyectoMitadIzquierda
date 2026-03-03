package projectleft;

import java.util.Scanner;

public class ProjectLeft {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos met = new Metodos();
        int opcion = 0, n = 0;
        System.out.print("ingrese la dimension: ");
        n = sc.nextInt();

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Opción 1");
            System.out.println("2. Opción 2");
            System.out.println("3. Opción 3");
            System.out.println("4. Opción 4");
            System.out.println("5. Opción 5");
            System.out.println("6. Opción 6");
            System.out.println("7. Opción 7");
            System.out.println("8. Opción 8");
            System.out.println("9. Opción 9");
            System.out.println("10. Opción 10");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            // Validación básica
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
            } else {
                System.out.println("Entrada inválida.");
                sc.next(); 
                continue;
            }

            switch (opcion) {

                case 1:
                    System.out.println("Ejecutando opción 1");
                    break;

                case 2:
                    System.out.println("Ejecutando opción 2");
                    break;

                case 3:
                    System.out.println("Ejecutando opción 3");
                    break;

                case 4:
                    System.out.println("Ejecutando opción 4");
                    break;

                case 5:
                    System.out.println("Ejecutando opción 5");
                    break;

                case 6:
                     objProducto[][] m = new objProducto[n][n];
                     m = met.llenar(m, sc);
                     m = met.Buscar(m, n);
                     met.MostrarMatriz(m);
                    break;

                case 7:
                    System.out.println("Ejecutando opción 7");
                    break;

                case 8:
                    System.out.println("Ejecutando opción 8");
                    break;

                case 9:
                    System.out.println("Ejecutando opción 9");
                    break;

                case 10:
                    System.out.println("Ejecutando opción 10");
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción fuera de rango.");
            }

        } while (opcion != 0);

        sc.close();
    }
}