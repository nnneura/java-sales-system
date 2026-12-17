/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casoevaluado2;

import java.text.DecimalFormat; // importa la clase para dar formato a los decimales

/**
 *
 * @author Nicolás Santana Prado
 */
public class Principal { // declara la clase principal que contiene el main
    
    public static void main(String[] args) { // método main donde inicia la ejecución
        
        DecimalFormat df = new DecimalFormat("0.00"); // crea el formato para dos decimales
        
        // creación del primer objeto vendedor
        Vendedor vendedor1 = new Vendedor("Pepito Lopez", "1-1111-1111", 25, "v001", 450.00, 3200.00, 0.05); 
        
        // creación del segundo objeto vendedor
        Vendedor vendedor2 = new Vendedor("Sutano Morales", "2-2222-2222", 30, "v002", 500.00, 2500.00, 0.04); 
        
        // mostrar información y cálculos del primer vendedor
        vendedor1.mostrarInformacion(); 
        System.out.println("comisión obtenida: " + df.format(vendedor1.calcularComision())); 
        System.out.println("pago semanal: " + df.format(vendedor1.calcularPagoSemanal())); 
        
        System.out.println(); // línea en blanco para separar
        
        // mostrar información y cálculos del segundo vendedor
        vendedor2.mostrarInformacion(); 
        System.out.println("comisión obtenida: " + df.format(vendedor2.calcularComision())); 
        System.out.println("pago semanal: " + df.format(vendedor2.calcularPagoSemanal())); 
    } 
}