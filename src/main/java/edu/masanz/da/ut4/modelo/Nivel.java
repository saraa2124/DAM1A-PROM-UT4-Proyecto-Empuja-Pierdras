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
        if (this.personaje == null){
            throw new RuntimeException("NO CONTIENE PERSONAJE(" + Const.JUGADOR + ")");
        }
    }

    public Personaje buscarPersonaje() {

        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                if (Const.JUGADOR.equals(obtenerCasilla(fila, columna))){
                    return new Personaje(fila, columna);
                }
            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {

        if (!contiene(fila,columna)) {
        return null;
        }
        int poscicion = fila * (getColumnas() + 1) + columna;

        return  nivelActual.substring(poscicion, poscicion+1);

    }

    public void modificarCasilla(int fila, int columna, String casilla) {

    if (fila >= 0 && fila < getFilas() && columna >= 0 && columna < getColumnas()){

        int poscicion = fila * (getColumnas() + 1) + columna;

        String inicio = nivelActual.substring(0, poscicion);
        String ultimo = nivelActual.substring(poscicion +1 );

        nivelActual = inicio + casilla +ultimo;

    }



    }

    public boolean contiene(int fila, int columna) {
        return !(fila < 0 || columna < 0 ||fila >= getFilas() || columna >= getColumnas());
    }

    public int getFilas() {
        int contador = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
           if (nivelActual.charAt(i) == '\n'){
               contador++;
           }
        }

        return contador+1;

    }

    public int getColumnas() {
        return 0;

    }

    public boolean estaTerminada() {
        return false;
    }

    public boolean mover(String accion) {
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
