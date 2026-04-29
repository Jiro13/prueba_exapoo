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
        String rpta="s";
        EstudianteControlador ec = new EstudianteControlador();
        while(rpta.equals("s"))
        {
            System.out.println("Ingrese el nombre del estudiante");
            String n=sc.nextLine();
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
            
            System.out.println("Desea agregar otro estudiante: s/n");
            rpta=sc.nextLine();
            
        }   
        System.out.println("Listando los estudiantes");
        ec.listar();
                
    }
    
}
