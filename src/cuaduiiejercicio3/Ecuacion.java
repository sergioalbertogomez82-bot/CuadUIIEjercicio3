/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sergi
 */
package cuaduiiejercicio3;
public class Ecuacion {
    // Coeficientes de la ecuación
    double a = 1;
    double b = 5;
    double c = 2;

    // Método que evalúa la ecuación ax^3 + bx^2 - cx + 3
    public double valorParaX(double x) {
        return (a * Math.pow(x, 3)) + (b * Math.pow(x, 2)) - (c * x) + 3;
    }
}
