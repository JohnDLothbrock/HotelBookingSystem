/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/** ******************************************
 *Universidad Fidelitas                      *
 *Programacion Cliente/servidor concurrente  *
 *Autor: Juan Andrey Urena Chaves            *
 *Fecha: 11/02/2024                          *
 *                                           *
 *********************************************/

package com.mycompany.casopractico;

public class Habitacion extends Persona{
    protected int numero;           //Definicion de atributo de clase
    protected boolean ocupada;      //Definicion de atributo de clase
    
    public Habitacion(int numero, boolean ocupada, String nombre, String apellido1, String apellido2, String cedula, String nacionalidad, String numeroTelefonico, String correoElectronico, String habitacionAsig){
        super(nombre, apellido1, apellido2, cedula, nacionalidad, numeroTelefonico, correoElectronico); //Decalaracion de los atributos de la clase Persona
        this.numero = numero;
        this.ocupada = ocupada;
    }//Final del constructor Habitacion

    //Definicion de los Getters and Setters
    public int getNumero() {
        return numero;
    }//Final de getNumero

    public void setNumero(int numero) {
        this.numero = numero;
    }//Final de setNumero

    public boolean isOcupada() {
        return ocupada;
    }//Final de isOcupada

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }//Final de setOcupada
    
}//Final de la clase Habitacion
