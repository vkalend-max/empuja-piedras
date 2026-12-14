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
                    return new Personaje(i , j);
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
            if (nivelActual.charAt(i) == '\n' ){
                filaActual ++;
                columnaActual = 0;
            }else {
                if (filaActual == fila  && columnaActual == columna) {
//                    return String.valueOf(nivelActual.charAt(i));
                    return nivelActual.charAt(i) + "";
//                    if (nivelActual.charAt(i) == 'J') {
//                        return "J";
//                    }
//                    if (nivelActual.charAt(i) == 'D') {
//                        return "D";
//                    }
//                    if (nivelActual.charAt(i) == 'P') {
//                        return "P";
//                    }
//                    if (nivelActual.charAt(i) == '*') {
//                        return "*";
//                    }
//                    if (nivelActual.charAt(i) == '+') {
//                        return "+";
//                    }
//                    if (nivelActual.charAt(i) == '.'){
//                        return ".";
//                    }
                }
                columnaActual++;
            }
        }
        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
//        if (contiene(fila, columna) && casilla != null && casilla.length() == 1 ) {
//            int filaActual = 0;
//            int columnaActual = 0;
//            String nuevaNivel = "";
//
//            for (int i = 0; i < nivelActual.length(); i++) {
//                if (nivelActual.charAt(i) == '\n'){
//                    filaActual++;
//                    columnaActual = 0;
//                    nuevaNivel += "\n";
//                }else {
//                    if (filaActual == fila && columnaActual == columna){
//                        nuevaNivel += casilla;
//                    }else {
//                        nuevaNivel += nivelActual.charAt(i);
//                    }
//                    columnaActual++;
//                }
//            }
//            nivelActual = nuevaNivel;
//        }
        if (contiene(fila, columna)) {
            int posicion = fila * (getColumnas() + 1) + columna;
            nivelActual = nivelActual.substring(0, posicion) + casilla + nivelActual.substring(posicion + 1);
        }
    }

    public boolean contiene(int fila, int columna) {
        return fila >= 0
                && columna >= 0
                && fila < getFilas()
                && columna < getColumnas();
    }

    public int getFilas() {
        int fila = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n'){
                fila++;
            }
        }
        return fila;
    }

    public int getColumnas() {
        int columna = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) ==  '\n'){
                break;
            }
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
        if (accion == null || estaTerminada()) {
            return false;
        }
        int filaDest = personaje.getFila();
        int colDest = personaje.getColumna();

        if (accion.equals("W")) {
            filaDest--;
        } else if (accion.equals("A")) {
            colDest--;
        } else if (accion.equals("S")) {
            filaDest++;
        } else if (accion.equals("D")) {
            colDest++;
        } else {
            return false;
        }

        if (!contiene(filaDest, colDest)){
            return false;
        }

        String casillaDest = obtenerCasilla(filaDest , colDest);

        if (casillaDest.equals(Const.LIBRE)) {
            modificarCasilla(personaje.getFila(), personaje.getColumna(), Const.LIBRE);
            modificarCasilla(filaDest, colDest, Const.JUGADOR);
            personaje.setFila(filaDest);
            personaje.setColumna(colDest);
            return true;
        }

        if (casillaDest.equals(Const.PIEDRA)){
            int filaPiedra = filaDest + (filaDest - personaje.getFila());
            int colPiedra = colDest + (colDest - personaje.getColumna());

            if (!contiene(filaPiedra , colPiedra)){
                return false;
            }

            String casillaPiedra = obtenerCasilla(filaPiedra , colPiedra);

            if (casillaPiedra.equals(Const.LIBRE)) {
                modificarCasilla(filaPiedra, colPiedra, Const.PIEDRA);
            } else if (casillaPiedra.equals(Const.DESTINO)) {
                modificarCasilla(filaPiedra, colPiedra, Const.COLOCADA);
            } else {
                return false;
            }
            modificarCasilla(personaje.getFila(), personaje.getColumna(), Const.LIBRE);
            modificarCasilla(filaDest, colDest, Const.JUGADOR);
            personaje.setFila(filaDest);
            personaje.setColumna(colDest);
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
        if (accion == null || estaTerminada() || accion.equals("0")) {
            return;
        }
        if (accion.equals("W") || accion.equals("D") || accion.equals("A") || accion.equals("S")){
            if (mover(accion)){
                GUI.mostrarMensaje("Posicion: (fila) "+ personaje.getFila() + " , (columna) " + personaje.getColumna());
            }
        }else {
            GUI.mostrarMensaje("Invalido");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
//        nivelActual = nivelInicial;
//        int filaInicial = 0;
//        int columnaInicial = 0;
//
//        for (int i = 0; i < nivelActual.length(); i++) {
//            if (nivelActual.charAt(i) == '\n'){
//                filaInicial++;
//                columnaInicial = 0;
//            }else{
//                if (nivelActual.charAt(i) == 'J'){
//                    personaje.setColumna(columnaInicial);
//                    personaje.setFila(filaInicial);
//                    return;
//                }
//                columnaInicial++;
//            }
//        }

        Nivel nivel = Util.generarNivel(numNivel + 1);
        nivelInicial = nivel.getNivelInicial();
        titulo = nivel.getTitulo();
        numNivel = nivel.getNumNivel();
        nivelActual  = nivelInicial;
        personaje = buscarPersonaje();
    }

    public void siguienteNivel() {
        int siguiente = numNivel + 1;
        if ( siguiente > Util.getTotalNiveles() ){
            siguiente = 0;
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
