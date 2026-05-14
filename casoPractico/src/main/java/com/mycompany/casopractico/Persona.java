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

public class Persona {

//Definicion de los atributos de la clase
    protected String nombre;                //Definicion de atributo de clase
    protected String apellido1;             //Definicion de atributo de clase
    protected String apellido2;             //Definicion de atributo de clase
    protected String cedula;                //Definicion de atributo de clase
    protected String nacionalidad;          //Definicion de atributo de clase
    protected String numeroTelefonico;      //Definicion de atributo de clase
    protected String correoElectronico;     //Definicion de atributo de clase

    //Constructor vacio Persona
    public Persona() {
        this.nombre = "N/A";                                //Inicialización
        this.apellido1 = "N/A";                             //Inicialización
        this.apellido2 = "N/A";                             //Inicialización
        this.cedula = "XYYYZZZZ";                           //Inicialización
        this.nacionalidad = "Costarricense";                //Inicialización
        this.numeroTelefonico = "929292292";                //Inicialización
        this.correoElectronico = "objetopersona@gmail.com"; //Inicialización
        
        
    }//Final de constructor vacio Persona
    
    //Constructor con todos los atributos
    public Persona(String nombre, String Apellido1, String Apellido2, String cedulaID, String Nacionalidad, String numero_Telefonico, String correoElectronicod) {
        this.nombre = nombre;                            //Inicializacion
        this.apellido1 = Apellido1;                      //Inicializacion
        this.apellido2 = Apellido2;                      //Inicializacion
        this.cedula = cedulaID;                          //Inicializacion
        this.nacionalidad = Nacionalidad;                //Inicialización
        this.numeroTelefonico = numero_Telefonico;        //Inicialización
        this.correoElectronico = correoElectronicod;      //Inicialización
    }//Final del constructor personalizado
    
    //Definicion de los Getters and Setters
    public String getNombre() {
        return nombre;
    }//Final de getNombre

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }//Final de setNombre

    public String getApellido1() {
        return apellido1;
    }//Final de getApellido1
    
    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }//Final de setApellido1

    public String getApellido2() {
        return apellido2;
    }//Final de getApellido2

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }//Final de setApellido2

    public String getCedula() {
        return cedula;
    }//Final de getCedula

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }//Final de setCedula

    public String getNacionalidad() {
        return nacionalidad;
    }//Final de getNacionalidad

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }//Final de setNacionalidad

    public String getNumeroTelefonico() {
        return numeroTelefonico;
    }//Final de getNumeroTelefonico

    public void setNumeroTelefonico(String numeroTelefonico) {
        this.numeroTelefonico = numeroTelefonico;
    }//Final de setNumeroTelefonico

    public String getCorreoElectronico() {
        return correoElectronico;
    }//Final de getCorreoElectronico

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }//Final de setCorreoElectronico
    
    
}//Final de la clase Persona

