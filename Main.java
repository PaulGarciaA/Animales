package interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<IAnimal> animales = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 6) {
            menu();
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer de entrada

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre del perro: ");
                    animales.add(new Perro(scanner.nextLine()));
                    break;
                case 2:
                    System.out.print("Ingrese nombre del gato: ");
                    animales.add(new Gato(scanner.nextLine()));
                    break;
                case 3:
                    System.out.println("\n--- Lista de animales ---");
                    for (IAnimal a : animales) {
                        Animal ani = (Animal) a;
                        System.out.println(ani.tipoAnimal() + ": " + ani.getNombre() + " -> " + a.comunicarse());
                    }
                    break;
                case 4:
                    System.out.println("\n--- Lista de Perros ---");
                    for (IAnimal a : animales) {
                        if (a instanceof Perro) {
                            System.out.println(((Animal) a).getNombre());
                        }
                    }
                    break;
                case 5:
                    System.out.println("\n--- Lista de Gatos ---");
                    for (IAnimal a : animales) {
                        if (a instanceof Gato) {
                            System.out.println(((Animal) a).getNombre());
                        }
                    }
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }

    public static void menu() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Ingrese perro");
        System.out.println("2. Ingrese gato");
        System.out.println("3. Mostrar lista completa");
        System.out.println("4. Mostrar perros");
        System.out.println("5. Mostrar gatos");
        System.out.println("6. Salir");
    }
}