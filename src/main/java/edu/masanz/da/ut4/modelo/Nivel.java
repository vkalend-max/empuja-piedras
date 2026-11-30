package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.numNivel = numNivel;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;

        this.personaje = buscarPersonaje();
        if (this.personaje == null){
            throw new RuntimeException();
        }
    }

    public Personaje buscarPersonaje() {
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                String casilla = obtenerCasilla(i , j);
                if (casilla.equals("J")){
                    Personaje p1 = new Personaje(i , j);
                    return p1;
                }
            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        if (fila < 0 || columna < 0 || fila >= getFilas() || columna >= getColumnas()){
            return null;
        }
        int filaActual = 0;
        int columnaActual = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelInicial.charAt(i) == '\n' ){
                filaActual ++;
                columnaActual = 0;
            }else {
                if (filaActual == fila  && columnaActual == columna) {
                    if (nivelActual.charAt(i) == 'J') {
                        return "J";
                    }
                    if (nivelActual.charAt(i) == 'D') {
                        return "D";
                    }
                    if (nivelActual.charAt(i) == 'P') {
                        return "P";
                    }
                    if (nivelActual.charAt(i) == '*') {
                        return "*";
                    }
                    if (nivelActual.charAt(i) == '+') {
                        return "+";
                    }
                }
                columnaActual++;
            }
        }
        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
        if (contiene(fila, columna) && casilla != null && casilla.length() == 1 ) {
            int filaActual = 0;
            int columnaActual = 0;
            String nuevaNivel = "";

            for (int i = 0; i < nivelActual.length(); i++) {
                if (nivelActual.charAt(i) == '\n'){
                    filaActual++;
                    columnaActual = 0;
                    nuevaNivel += "\n";
                }else {
                    if (filaActual == fila && columnaActual == columna){
                        nuevaNivel += casilla;
                    }else {
                        nuevaNivel += nivelActual.charAt(i);
                    }
                    columnaActual++;
                }
            }
            nivelActual = nuevaNivel;
        }
    }

    public boolean contiene(int fila, int columna) {
        return fila >= 0 && columna >= 0
                && fila < getFilas() && columna < getColumnas();
    }

    public int getFilas() {
        int fila = 1;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n'){
                fila++;
            }
        }
        return fila;
    }

    public int getColumnas() {
        int columna = 1;
        for (int i = 0; i < nivelActual.length(); i++) {
            columna++;
        }
        return columna;
    }

    public boolean estaTerminada() {
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == 'P'){
                return false;
            }
        }
        return true;
    }

    public boolean mover(String accion) {
        if (accion == null || estaTerminada()){
            return false;
        }
        if (accion.equals("W") || accion.equals("A") || accion.equals("S") || accion.equals("D") ){
            return true;
        }
        return false;
    }

    public void mostrarMapa() {
        GUI.nuevaLinea();
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                GUI.mostrarCasilla(obtenerCasilla(i , j));
            }
            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {
        if (accion.equals("0")){
            return;
        }
        if (accion.equals("W") || accion.equals("D") || accion.equals("A") || accion.equals("S")){
            if (mover(accion)){
                GUI.mostrarMensaje("Posicion:" + personaje.getFila() + " , " + personaje.getColumna());
            }
        }else {
            GUI.mostrarMensaje("Invalido");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
        nivelActual = nivelInicial;
        int filaInicial = 0;
        int columnaInicial = 0;

        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n'){
                filaInicial++;
                columnaInicial = 0;
            }else{
                if (nivelActual.charAt(i) == 'J'){
                    personaje.setColumna(columnaInicial);
                    personaje.setFila(filaInicial);
                    return;
                }
                columnaInicial++;
            }
        }
    }

    public void siguienteNivel() {
        int siguiente = numNivel+1;
        if ( siguiente > Util.getTotalNiveles() ){
            siguiente = 1;
        }
        Nivel generado = Util.generarNivel(siguiente);
        this.titulo = generado.titulo;
        this.numNivel = generado.numNivel;
        this.nivelActual = generado.nivelActual;
        this.nivelInicial = generado.nivelInicial;
        this.personaje = generado.personaje;

    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
