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
public class Empleado extends Persona { // declara la clase empleado y hereda de persona
    
    private String codigoEmpleado; // atributo código de empleado
    private double salarioBaseSemanal; // atributo salario base semanal
    
    public Empleado(String nombre, String identificacion, int edad, String codigoEmpleado, double salarioBaseSemanal) { // constructor de la clase empleado
        super(nombre, identificacion, edad); // llama al constructor de persona
        //setters
        setCodigoEmpleado(codigoEmpleado); 
        setSalarioBaseSemanal(salarioBaseSemanal);
    } 
    
    public String getCodigoEmpleado() { // método getter para obtener el código
        return codigoEmpleado; // retorna el valor del código
    } 
    
    public void setCodigoEmpleado(String codigoEmpleado) { // método setter para asignar el código
        this.codigoEmpleado = codigoEmpleado; // asigna el código recibido
    } 
    
    public double getSalarioBaseSemanal() { // método getter para obtener el salario
        return salarioBaseSemanal; // retorna el valor del salario
    } 
    
    public void setSalarioBaseSemanal(double salarioBaseSemanal) { // método setter para asignar el salario
        if (salarioBaseSemanal > 0) { // revisa que el salario sea mayor que cero
            this.salarioBaseSemanal = salarioBaseSemanal; // asigna el salario recibido
        } else { // se ejecuta si el salario es inválido
            System.out.println("el salario base semanal debe ser mayor que 0. se asignó 0.00."); 
            this.salarioBaseSemanal = 0.0; // asigna cero como valor corregido
        }
    }
    
    public double calcularPagoSemanal() { // método para calcular el pago semanal
        return salarioBaseSemanal; // retorna el salario base semanal
    } 
    
    @Override
    public void mostrarInformacion() { // método sobrescrito para mostrar la información
        DecimalFormat df = new DecimalFormat("0.00"); // crea el formato para dos decimales
        super.mostrarInformacion(); // llama al método de la superclase
        System.out.println("código de empleado: " + codigoEmpleado); // imprime el código
        System.out.println("salario base semanal: " + df.format(salarioBaseSemanal)); // imprime el salario con formato
    } 
}