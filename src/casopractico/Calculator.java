/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casopractico;

/**
 *
 * @author celes
 */
public class Calculator {
    
    public static double calcularTotal(double subtotal){
        double impuesto = subtotal * 0.13;
        double descuento = subtotal * 0.10;
        return subtotal - descuento + impuesto;
    }
    
    public static double calcularDescuento(double total, double porcentaje){
        return total - (total * porcentaje / 100);
    }
    
    
}
