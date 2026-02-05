/**
 * 
 */
package org.lapaloma.eedd.esa;

import org.lapaloma.eedd.esa.dao.ICuerpoCelesteDAO;
import org.lapaloma.eedd.esa.dao.array.CuerpoCelesteDaoArray;
import org.lapaloma.eedd.esa.vo.CuerpoCeleste;

/**
 * Clase principal que permite trabajar con entidades de la Agencia ESA (Agencia Europea del Espacio).
 * 
 * @author Alejandro Elvira Zurdo
 * @date 29 enero 2026
 */

public class AppPrincipalAgenciaESA {  // Modificado por AEZ en rama isidoronm

    /**
     * @param args
     */
    public static void main(String[] args) {

        ICuerpoCelesteDAO interfazAlumno= null;
        int idCuerpo= 2;  // Se usará para buscar el cuerpo Celeste que tiene como identificador 2
        System.out.println("Cuerpo celeste con identificador: " + idCuerpo + " [realizado por Alejandro Elvira Zurdo ]");

        interfazAlumno = new CuerpoCelesteDaoArray();
        // Consultar de Cuerpo Celeste por ID
        CuerpoCeleste cuerpoCeleste = null;
        cuerpoCeleste= interfazAlumno.obtenerCuerpoCelestePorID(idCuerpo);
        
        // Imprimiendo el contenido del cuerpo celeste obtenido
        System.out.println(cuerpoCeleste);
        
    }
}
