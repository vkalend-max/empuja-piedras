package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;

public class GUI {

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println("\nOpciones disponibles:");
        System.out.println("W. Mover arriba");
        System.out.println("A. Mover izquierda");
        System.out.println("S. Mover abajo");
        System.out.println("D. Mover derecha");
        System.out.println("0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        System.out.print("[" + simbolo + "]");
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {
        System.out.print("Introduce una acción:");
        Scanner scanner = new Scanner(System.in);
        String entrada = scanner.nextLine();
        if (entrada.isBlank() || entrada == null){
            return "0";
        }
        return entrada.trim().toUpperCase();
    }
}
