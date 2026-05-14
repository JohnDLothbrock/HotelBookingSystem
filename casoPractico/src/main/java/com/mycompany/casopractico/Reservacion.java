/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*********************************************
 *Universidad Fidelitas                      *
 *Programacion Cliente/servidor concurrente  *
 *Autor: Juan Andrey Urena Chaves            *
 *Fecha: 11/02/2024                          *
 *                                           *
 *********************************************/

package com.mycompany.casopractico;
import java.time.LocalDate;


public class Reservacion {
    //Definicion de los atributos de la clase
    private Persona persona;
    private LocalDate fecha;

    //Constructor para la clase Reservacion
    public Reservacion(Persona modelPersona, LocalDate fecha) {
        this.persona = modelPersona;
        this.fecha = fecha;
    }//Final para la clase Reservacion

    //Definicion de los Getters and Setters
    public Persona getPersona() {
        return persona;
    }//Final de getPersona

    public void setPersona(Persona persona) {
        this.persona = persona;
    }//Final de setPersona

    public LocalDate getFecha() {
        return fecha;
    }//Final de getFecha

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }//Final de setFecha
}
