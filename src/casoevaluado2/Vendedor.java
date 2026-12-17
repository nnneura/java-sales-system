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
public class Vendedor extends Empleado { // declara la clase vendedor y hereda de empleado
    
    private double ventasSemanales; // atributo ventas semanales
    private double porcentajeComision; // atributo porcentaje de comisión
    
    public Vendedor(String nombre, String identificacion, int edad, String codigoEmpleado, double salarioBaseSemanal, double ventasSemanales, double porcentajeComision) { // constructor de la clase vendedor
        super(nombre, identificacion, edad, codigoEmpleado, salarioBaseSemanal); // llama al constructor de empleado
        //setters
        setVentasSemanales(ventasSemanales);
        setPorcentajeComision(porcentajeComision);
    } 
    
    public double getVentasSemanales() { // método getter para obtener las ventas
        return ventasSemanales; // retorna el valor de las ventas
    } 
    
    public void setVentasSemanales(double ventasSemanales) { // método setter para asignar las ventas
        if (ventasSemanales >= 0) { // revisa que las ventas no sean negativas
            this.ventasSemanales = ventasSemanales; // asigna las ventas recibidas
        } else { // se ejecuta si las ventas son negativas
            System.out.println("las ventas semanales no pueden ser negativas. se asignó 0.00.");
            this.ventasSemanales = 0.0; // asigna cero como valor corregido
        } 
    } 
    
    public double getPorcentajeComision() { // método getter para obtener el porcentaje
        return porcentajeComision; // retorna el valor del porcentaje
    } 
    
    public void setPorcentajeComision(double porcentajeComision) { // método setter para asignar el porcentaje
        if (porcentajeComision >= 0.0 && porcentajeComision <= 1.0) { // revisa que esté en formato decimal
            this.porcentajeComision = porcentajeComision; // asigna el porcentaje recibido
        } else if (porcentajeComision > 1.0) { // se ejecuta si parece estar en porcentaje entero
            this.porcentajeComision = porcentajeComision / 100.0; // convierte el valor a decimal
            System.out.println("el porcentaje se guarda como decimal. ejemplo: 5% se registra como 0.05. se corrigió.");
        } else { // se ejecuta si el porcentaje es negativo
            this.porcentajeComision = 0.0; // asigna cero como valor corregido
            System.out.println("el porcentaje de comisión no puede ser negativo. se asignó 0.00.");
        }
    } 
    
    public double calcularComision() { // método para calcular la comisión
        return ventasSemanales * porcentajeComision; // retorna ventas multiplicadas por porcentaje
    } 
    
    @Override
    public double calcularPagoSemanal() { // método sobrescrito para calcular el pago
        return super.calcularPagoSemanal() + calcularComision(); // suma salario base más comisión
    } 
    
    @Override
    public void mostrarInformacion() { // método sobrescrito para mostrar la información
        DecimalFormat df = new DecimalFormat("0.00"); // crea el formato para dos decimales
        System.out.println("datos del vendedor"); // imprime encabezado
        super.mostrarInformacion(); // llama al método de la superclase
        System.out.println("ventas semanales: " + df.format(ventasSemanales)); // imprime las ventas con formato
        System.out.println("porcentaje de comisión: " + df.format(porcentajeComision * 100) + "%"); // imprime el porcentaje con formato
    } 
}