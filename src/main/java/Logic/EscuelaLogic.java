/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import Model.*;

/**
 *
 * @author johan
 */
public class EscuelaLogic {
    private Persona[] personas;
    private int contador;
    
    public EscuelaLogic(int capacidad){
        personas = new Persona[capacidad];
        contador = 0;
    }
    
    public void registrarPersona(Persona persona){
        if(contador < personas.length){
            personas[contador] = persona;
            contador++;
            System.out.println("Persona registrada con exito \n");
        } else {
            System.out.println("No hay espacio disponible para los registros");
        }
    }
    
    public void mostrarPersonas(){
        System.out.println("=== Listado de Personas ===");
        for(int i = 0; i < contador; i++){
            personas[i].presentarse();
        }
    }
}
