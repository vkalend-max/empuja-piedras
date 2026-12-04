package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Util {

    public static Nivel generarNivel(int n) {
        if (n < 0 || n >= getTotalNiveles()){
            return null;
        }
        String[] bloques = Const.NIVELES.split("\n\n");
        String[] lineas = bloques[n].split("\n", 2);
        String titulo = lineas[0];
        String texto = lineas[1];
        return new Nivel(titulo, texto, n);
    }

    public static int getTotalNiveles() {
        return Const.NIVELES.split("\n\n").length;
    }
}
