package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Util {
    public static Nivel generarNivel(int n) {
//        if (n < 0){
//            return null;
//        }
//        Nivel nivel = null;
//        int idxDesde = 0;
//        int idxHasta = Const.NIVELES.length();
//        String txtBloque = "";
//        if (n == 0) {
//            idxHasta = Const.NIVELES.indexOf("---");
//            if (idxHasta == -1) {
//                idxHasta = Const.NIVELES.length();
//            }
//            txtBloque = Const.NIVELES.substring(idxDesde, idxHasta);
//            String titulo = txtBloque.substring(0, txtBloque.indexOf('\n'));
//            String txtNivel = txtBloque.substring(txtBloque.indexOf('\n') + 1);
//            nivel = new Nivel(titulo, txtNivel, n);
//        } else {
//            idxDesde = Const.NIVELES.indexOf("---");
//            idxHasta = Const.NIVELES.indexOf("---", idxDesde + 3);
//            int cont = 1;
//            while (cont < n) {
//                if (idxHasta == -1) {
//                    return null;
//                }
//                idxDesde = idxHasta;
//                idxHasta = Const.NIVELES.indexOf("---", idxDesde + 3);
//                cont++;
//            }
//            if (idxHasta == -1) {
//                idxHasta = Const.NIVELES.length();
//            }
//            txtBloque = Const.NIVELES.substring(idxDesde + 4, idxHasta);
//            String titulo = txtBloque.substring(0, txtBloque.indexOf('\n'));
//            String txtNivel = txtBloque.substring(txtBloque.indexOf('\n') + 1);
//            nivel = new Nivel(titulo, txtNivel, n);
//        }
//        return nivel;

        int startIn = 0;
        int endIn = Const.NIVELES.indexOf("---\n");
        for (int i = 1; i <= n; i++) {
            startIn = endIn +4;
            endIn = Const.NIVELES.indexOf("---\n", startIn);
        }
        endIn = endIn == -1 ? Const.NIVELES.length() : endIn;
        int idxTitle = Const.NIVELES.indexOf("\n", startIn);
        String titulo = Const.NIVELES.substring(startIn, idxTitle);
        String txtNivel = Const.NIVELES.substring(idxTitle+1, endIn);
        return new Nivel(titulo, txtNivel, n);
    }

    public static int getTotalNiveles() {
//        int numNiveles = 0;
//        if (Const.NIVELES.isBlank()) {return 0;}
//        int idxSeparador = Const.NIVELES.indexOf("---");
//        if (idxSeparador == -1){return 1;}
//        numNiveles = 1;
//        while (idxSeparador != -1) {
//            idxSeparador = Const.NIVELES.indexOf("---"
//                    , idxSeparador + 3);
//            numNiveles++;
//        }
//        return numNiveles;
//    }
        int numNiveles = 0;
        int startIn = 0;
        int endIn = Const.NIVELES.indexOf("---\n");
        boolean masNiveles = true;
        while (masNiveles) {
            startIn = endIn + 4;
            endIn = Const.NIVELES.indexOf("---\n", startIn);
            if (endIn == -1) {
                masNiveles = false;
            }
            numNiveles++;
        }
        return numNiveles;
    }
}
