/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gui;

import Logic.EscuelaLogic;
import Model.*;
import java.util.Scanner;

/**
 *
 * @author johan
 */
public class MainEscuela {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EscuelaLogic escuela = new EscuelaLogic(10);
        
        int opcion;
        do{
            System.out.println("\n=== Menu escolar ===");
            System.out.println("1. registrar estudiante");
            System.out.println("2. registrar profesor");
            System.out.println("3. mostrar personas");
            System.out.println("0. salir");
            System.out.print("opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch(opcion){
                case 1:
                    System.out.print("Nombre: ");
                    String nombreE = sc.nextLine();
                    System.out.print("Edad: ");
                    int edadE = sc.nextInt(); sc.nextLine();
                    System.out.print("Grado: ");
                    String grado = sc.nextLine();
                    
                    escuela.registrarPersona(new Estudiante(nombreE, edadE, grado));
                    break;
                    
                case 2:
                    System.out.print("Nombre: ");
                    String nombreP = sc.nextLine();
                    System.out.print("Edad: ");
                    int edadP = sc.nextInt(); sc.nextLine();
                    System.out.print("Materia: ");
                    String materia = sc.nextLine();
                    
                    escuela.registrarPersona(new Profesor(nombreP, edadP, materia));
                    break;
                    
                case 3:
                    escuela.mostrarPersonas();
                    
                case 0:
                    System.out.println("Saliendo del sistema.....");
                    break;
                    
                default:
                    System.out.println("Opcion no valida");
            }
        } while (opcion != 0);
        
        sc.close();
    }
    
}
