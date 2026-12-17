/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casoevaluado2;

/**
 *
 * @author Nicolás Santana Prado
 */
public class Persona { // declara la clase persona como clase base
    
    private String nombre; // atributo nombre
    private String identificacion; // atributo identificación
    private int edad; // atributo edad
    
    public Persona(String nombre, String identificacion, int edad) { // constructor de la clase persona
        //setters
        setNombre(nombre); 
        setIdentificacion(identificacion);
        setEdad(edad);
    } 
    
    public String getNombre() { // método getter para obtener el nombre
        return nombre; // retorna el valor del nombre
    } 
    
    public void setNombre(String nombre) { // método setter para asignar el nombre
        if (nombre != null && !nombre.trim().isEmpty()) { // revisa que el nombre no sea nulo 
            this.nombre = nombre; // asigna el nombre recibido
        } else { // se ejecuta si el nombre es nulo o vacío
            System.out.println("El nombre no puede estar vacío. se asignó 'sin nombre'."); 
            this.nombre = "sin nombre"; // asigna un valor por defecto
        }
    }
    
    public String getIdentificacion() { // método getter para obtener la identificación
        return identificacion; // retorna el valor de la identificación
    } 
    
    public void setIdentificacion(String identificacion) { // método setter para asignar la identificación
        this.identificacion = identificacion; // asigna la identificación recibida
    } 
    
    public int getEdad() { // método getter para obtener la edad
        return edad; // retorna el valor de la edad
    } 
    
    public void setEdad(int edad) { // método setter para asignar la edad
        if (edad >= 18) { // revisa que la edad sea mayor o igual a 18
            this.edad = edad; // asigna la edad recibida
        } else { // se ejecuta si la edad es menor que 18
            System.out.println("la edad debe ser mayor o igual a 18 años.");
            this.edad = 18; // asigna 18 como valor corregido
        } 
    } 
    
    public void mostrarInformacion() { // método para mostrar la información básica
        System.out.println("nombre: " + nombre); // imprime el nombre
        System.out.println("identificación: " + identificacion); // imprime la identificación
        System.out.println("edad: " + edad); // imprime la edad
    } 
} 
