package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Util {

    public static Nivel generarNivel(int n) {
        if (n < 0 || n >= getTotalNiveles()){
            return null;
        }
        String texto = Const.NIVELES;
        int inucio =  0;

        // TODO: falta cosas
        return null;
    }

    public static int getTotalNiveles() {
        return 0;
    }
}
