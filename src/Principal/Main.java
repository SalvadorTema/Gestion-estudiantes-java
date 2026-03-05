package Principal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Variables Globales: Atributos estáticos para persistencia de datos
    static List<String> estudiantes = new ArrayList<>();
    static List<Double> calificaciones = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        System.out.println("--- SISTEMA DE GESTIÓN ESCOLAR ---");

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1: agregarEstudiante(); break;
                case 2: mostrarEstudiantes(); break;
                case 3: calcularPromedio(); break;
                case 4: mostrarMejorEstudiante(); break;
                case 5: System.out.println("Finalizando programa..."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
        
        scanner.close();
    }

    // --- MÉTODOS DE TAREA ÚNICA ---

    static void mostrarMenu() {
        System.out.println("\n1. Agregar estudiante");
        System.out.println("2. Mostrar lista");
        System.out.println("3. Calcular promedio");
        System.out.println("4. Ver mejor calificación");
        System.out.println("5. Salir");
    }

    static void agregarEstudiante() {
        System.out.print("Nombre del estudiante: ");
        String nombre = scanner.nextLine();
        double calificacion = leerDouble("Calificación (0-10): ");
        
        estudiantes.add(nombre);
        calificaciones.add(calificacion);
        System.out.println("Registro exitoso.");
    }

    static void mostrarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println((i+1) + ". " + estudiantes.get(i) + " | Nota: " + calificaciones.get(i));
        }
    }

    static void calcularPromedio() {
        if (calificaciones.isEmpty()) {
            System.out.println("No hay notas para promediar.");
            return;
        }
        double suma = 0;
        for (double c : calificaciones) suma += c;
        System.out.printf("El promedio general es: %.2f\n", (suma / calificaciones.size()));
    }

    static void mostrarMejorEstudiante() {
        if (calificaciones.isEmpty()) return;
        
        int indiceMax = 0;
        for (int i = 1; i < calificaciones.size(); i++) {
            if (calificaciones.get(i) > calificaciones.get(indiceMax)) {
                indiceMax = i;
            }
        }
        System.out.println("Mejor estudiante: " + estudiantes.get(indiceMax) + " (" + calificaciones.get(indiceMax) + ")");
    }

    // --- MÉTODOS DE VALIDACIÓN ---

    static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número entero.");
            }
        }
    }

    static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(scanner.nextLine());
                if (valor < 0 || valor > 10) throw new Exception(); 
                return valor;
            } catch (Exception e) {
                System.out.println("Error: Ingrese una nota válida entre 0 y 10.");
            }
        }
    }
}