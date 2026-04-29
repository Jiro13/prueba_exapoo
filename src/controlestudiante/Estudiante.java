/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlestudiante;

/**
 *
 * @author UCC20300
 */
public class Estudiante {
    private String nombre;
    private int edad;
    private String carrera;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    
    public void verDatos(){
        System.out.println("Estudiante nombre: "+this.nombre+" edad: "+this.edad
                +" carrera: "+this.carrera);
    }
    
    
    
}
