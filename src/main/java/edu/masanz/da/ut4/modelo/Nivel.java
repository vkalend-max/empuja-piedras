package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

import java.util.Random;
import java.util.Scanner;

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
        if (contiene(fila, columna) && casilla.length() == 1 && casilla != null) {
            // TODO: falta hacer algo mas???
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
        return false;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return null;
    }

    public void reiniciar() {
    }

    public void siguienteNivel() {
    }

    public int getNumNivel() {
        return 0;
    }

    public String getNivelInicial() {
        return null;
    }
}
