/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuaduiiejercicio3;

/**
 *
 * @author sergi
 */
public class CuadUIIEjercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ecuacion ecuacion = new Ecuacion();

        double x = 2; // puedes cambiar este valor para probar
        double resultado = ecuacion.valorParaX(x);

        System.out.println("El resultado de la ecuacion para x = " + x + " es: " + resultado);
    }    
}
