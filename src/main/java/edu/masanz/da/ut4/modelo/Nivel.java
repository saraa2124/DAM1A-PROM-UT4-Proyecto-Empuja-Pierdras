package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;


    public Nivel(String titulo, String nivel, int numNivel) throws RuntimeException {

        this.titulo = titulo;
        this.numNivel = numNivel;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;

        this.personaje = buscarPersonaje();
        if (this.personaje == null) {
            throw new RuntimeException("NO CONTIENE PERSONAJE(" + Const.JUGADOR + ")");
        }
    }

    public Personaje buscarPersonaje() {

        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                if (Const.JUGADOR.equals(obtenerCasilla(fila, columna))) {
                    return new Personaje(fila, columna);
                }
            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {

        if (!contiene(fila, columna)) {
            return null;
        }
        int poscicion = fila * (getColumnas() + 1) + columna;

        return nivelActual.substring(poscicion, poscicion + 1);

    }

    public void modificarCasilla(int fila, int columna, String casilla) {

        if (fila >= 0 && fila < getFilas() && columna >= 0 && columna < getColumnas()) {

            int poscicion = fila * (getColumnas() + 1) + columna;

            String inicio = nivelActual.substring(0, poscicion);
            String ultimo = nivelActual.substring(poscicion + 1);

            nivelActual = inicio + casilla + ultimo;

        }


    }

    public boolean contiene(int fila, int columna) {
        return !(fila < 0 || columna < 0 || fila >= getFilas() || columna >= getColumnas());
    }

    //Obtiene la cantidad de filas del texto del nivel.
    // En los datos proporcionados, cada fila termina en un salto de línea.
    public int getFilas() {
        int contador = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n') {
                contador++;
            }
        }

        return contador + 1;

    }
//	Obtiene la anchura de la primera fila, sin contar su salto de línea.
    public int getColumnas() {

        int contador = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n') {
                break;
            }
            contador++;
        }

        return contador;

    }

    //Devuelve true cuando no queda ninguna casilla P en el tablero actual.
    public boolean estaTerminada() {
        return !nivelActual.contains(Const.JUGADOR);
    }

    // TODO Realiza un desplazamiento o un empuje según las reglas descritas.
    // Devuelve true si se realiza y false si se rechaza.
    //  También rechaza null, direcciones distintas de W/A/S/D y movimientos con el nivel terminado.
    //  Una cadena como DD no representa dos movimientos.
    public boolean mover(String accion) {

        int fila = personaje.getFila();
        int columna = personaje.getColumna();

        //También rechaza null
        if (accion == null) {
            return false;
        }
        // movimientos con el nivel terminado
        if (estaTerminada()) {
            return false;
        }

        // Una cadena como DD no representa dos movimientos
        if (accion.length() > 1){
            return false;
        }

        accion = accion.toUpperCase();

        //direcciones distintas de W/A/S/D

       //TODO Realiza un desplazamiento o un empuje según las reglas descritas
        if (accion.equals("W") || accion.equals("S") || accion.equals("D") || accion.equals("A")) {
            switch (accion) {
                case "W" -> fila -= 1;
                case "D" -> columna += 1;
                case "S" -> fila += 1;
                case "A" -> columna -= 1;
                default -> {
                    return false;
                }
            }
            personaje.setFila(fila);
            personaje.setColumna(columna);
            return true;
        }

        return false;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return "";
    }

    public void reiniciar() {
    }

    public void siguienteNivel() {

    }

    public int getNumNivel() {
        return 0;
    }

    public String getNivelInicial() {
        return "";
    }
}
