package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;

public class GUI {

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println("    W. Mover arriba\n" +
                "    A. Mover izquierda\n" +
                "    S. Mover abajo\n" +
                "    D. Mover derecha\n" +
                "    0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        System.out.print("[ ]");
    }

    public static void nuevaLinea() {
        System.out.println("");
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {

        System.out.println("Introduce una acción:")
        ;return null;
    }

    public static void main(String[] args) {
        GUI.mostrarMenu();
        GUI.nuevaLinea();
        GUI.mostrarMenu();
    }
}
