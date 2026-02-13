/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
/**
 *
 * @author cuba
 */
public class Util {

    public static boolean validarCedula(String cedula) {
        if (cedula == null) return false;

        cedula = cedula.trim();
        if (!cedula.matches("\\d{10}")) return false;

        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (provincia < 1 || provincia > 24) return false;

        int tercerDig = Character.getNumericValue(cedula.charAt(2));
        if (tercerDig < 0 || tercerDig > 5) return false; // persona natural

        int suma = 0;

        for (int i = 0; i < 9; i++) {
            int d = Character.getNumericValue(cedula.charAt(i));

            if (i % 2 == 0) {
                d = d * 2;
                if (d > 9) d -= 9;
            }

            suma += d;
        }

        int mod = suma % 10;
        int digVerificador = (mod == 0) ? 0 : (10 - mod);

        int ultimo = Character.getNumericValue(cedula.charAt(9));
        return digVerificador == ultimo;
    }
}
