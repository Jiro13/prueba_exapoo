/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlestudiante;

import java.util.Scanner;

/**
 *
 * @author UCC20300
 */
public class ControlEstudiante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int op;
        EstudianteControlador ec = new EstudianteControlador();
        
        do
        {
            System.out.println("Ingrese una opcion");
            System.out.println("1. aGREGA");
            System.out.println("1. LISTAR");
            System.out.println("3. Salir");
            op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1 -> {
                    System.out.println("Ingrese el nombre del estudiante");
                    String n= sc.nextLine();
                    System.out.println("Ingrese la edad");
                    int e=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Ingrese la carrera");
                    String c=sc.nextLine();
                    Estudiante estu = new Estudiante();
                    estu.setNombre(n);
                    estu.setEdad(e);
                    estu.setCarrera(c);
                    estu.verDatos();
                    ec.agregar(estu);
                }
                case 2 -> {
                    System.out.println("Listando los estudiantes");
                    ec.listar();
                }
                case 3 -> System.out.println("Saliendo");
                case 4 -> {
                    System.out.println("Ingrese el nombre a eliminar");
                    String nomel= sc.nextLine();
                    ec.eliminar(nomel);
                    ec.listar();
                    System.out.println("El estudiante a sido eliminado");
                }
                default -> {
                }
            }
        } while(op != 3);
        
                
    }
    
}
