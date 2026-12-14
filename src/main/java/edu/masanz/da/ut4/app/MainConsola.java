package edu.masanz.da.ut4.app;

import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class MainConsola {

    public static void main(String[] args) {
        GUI.mostrarTitulo();
        Nivel nivel = Util.generarNivel(1);
        GUI.mostrarMenu();
        nivel.mostrarMapa();
        GUI.nuevaLinea();
        boolean salir = false;
        while (!nivel.estaTerminada() && !salir){
            String accion = GUI.pedirAccion();
            if (accion.equals("0")){
                salir = true;
            }else {
                nivel.gestionarAccion(accion);
                nivel.mostrarMapa();
            }
        }
    }
}
