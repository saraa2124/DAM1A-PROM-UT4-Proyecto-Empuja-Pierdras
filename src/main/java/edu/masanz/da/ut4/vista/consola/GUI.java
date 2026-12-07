package edu.masanz.da.ut4.vista.consola;

import edu.masanz.da.ut4.conf.Const;

import java.util.Scanner;

public class GUI {
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";

   static Scanner scanner = new Scanner(System.in);

    public static void mostrarTitulo() {
        mostrarMensaje("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println(
                "Opciones disponibles:\n"
                + "    W. Mover arriba\n" +
                "    A. Mover izquierda\n" +
                "    S. Mover abajo\n" +
                "    D. Mover derecha\n" +
                "    0. Salir");

    }

    public static void mostrarCasilla(String simbolo) {
        switch (simbolo){
            case Const.LIBRE -> mostrarMensaje(simbolo);
            case Const.JUGADOR -> mostrarMensaje( AZUL + simbolo + RESET);
            case Const.PIEDRA -> mostrarMensaje(MAGENTA + simbolo + RESET);
            case Const.DESTINO -> mostrarMensaje(ROJO + simbolo + RESET );
            case Const.COLOCADA -> mostrarMensaje(VERDE + simbolo + RESET );
            case Const.SUPERPUESTO -> mostrarMensaje(CIAN + simbolo + RESET);
        }

    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {


        System.out.println("Introduce una acción:");
        String accion = scanner.nextLine().toUpperCase();

        if (accion.isBlank()){
            return "0";
        }
        return accion;
    }
}
