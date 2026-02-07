/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casopractico;

/**
 *
 * @author celes
 */
public class Main {
    
    public static void main(String[] args){ 
    
        double subtotal = 100;
        double total = Calculator.calcularTotal(subtotal);
        double totalConDescuento= Calculator.calcularDescuento(total, 10);
        
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Total a pagar: " + total);
        System.out.println("Total con 10% de descuento: " + totalConDescuento);
    
        
    
    }
}

