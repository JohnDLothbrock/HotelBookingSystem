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

//Seccion de importaciones
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Hoteles {
    //Definicion de los atributos de la clase
    protected String[] hoteles;  //Se declara el arreglo que mantiene los nombres de los hoteles
    protected List[][][][] reservaciones; //Se declara el arreglo que mantiene las reservaciones de los hoteles
    
    //Constructor para la clase Hoteles
    public Hoteles() {
        //Se inicializa el arreglo de nombres de los hoteles
        this.hoteles = new String[]{"Hotel Continental de New York",
                                    "Hotel Continental de Roma",
                                    "Hotel Continental de Marruecos",
                                    "Hotel Continental de Osaka Tokyo"};
        // Inicializamos la matriz de reservaciones
        this.reservaciones = new ArrayList[4][2][5][10]; // 4 hoteles, 2 torres, 5 pisos, 10 habitaciones
        for (int hotel = 0; hotel < 4; hotel++) {
            for (int torre = 0; torre < 2; torre++) {
                for (int piso = 0; piso < 5; piso++) {
                    for (int habitacion = 0; habitacion < 10; habitacion++) {
                        reservaciones[hotel][torre][piso][habitacion] = new ArrayList<>();
                    }
                }
            }
        }
    }//Final del constructor vacio
    
    //Definicion de los Getters and Setters
    public String[] getNombres() {
        return hoteles;
    }//Final de getNombres

    public void setNombres(String[] nombres) {
        this.hoteles = nombres;
    }//Final de setNombres

    public List[][][][] getReservaciones() {
        return reservaciones;
    }//Final de getReservaciones

    public void setReservaciones(List[][][][] reservaciones) {
        this.reservaciones = reservaciones;
    }//Final de setReservaciones
    
    // Método para mostrar las habitaciones disponibles para un hotel
    public void mostrarHabitacionesDisponibles(int hotel) {
        int totalHabitacionesDisponibles  = 0;
        System.out.println("Habitaciones disponibles para el Hotel " + hoteles[hotel] + ":");
        for (int torre = 0; torre < 2; torre++) {
            for (int piso = 0; piso < 5; piso++) {
                for (int habitacion = 0; habitacion < 10; habitacion++) {
                    if (reservaciones[hotel][torre][piso][habitacion].isEmpty()) {
                        totalHabitacionesDisponibles++;
                    }
                }
            }
        }//Final del bucle for anidado
        
        System.out.println(totalHabitacionesDisponibles);
    }//Final del metodo mostrarHabitacionesDisponibles
    
    // Método para mostrar las habitaciones disponibles para todos los hoteles
    public void mostrarHabitacionesHoteles(){
        int totalHabitacionesDisponibles = 0;
        for (int hotel = 0; hotel < 4; hotel++) {
            for (int torre = 0; torre < 2; torre++) {
                for (int piso = 0; piso < 5; piso++) {
                    for (int habitacion = 0; habitacion < 10; habitacion++) {
                        if (reservaciones[hotel][torre][piso][habitacion].isEmpty()) {
                            totalHabitacionesDisponibles++;
                        }
                    }
                }
            }
        }//Final del bucle for
        System.out.println("Total de habitaciones disponibles para todos los hoteles: " + totalHabitacionesDisponibles);
    }//Final del metodo mostrarHabitacionesHoteles
    
    // Método para hacer una reserva de habitación
    public void reservarHabitacion(int hotel, int torre, int piso, int habitacion, Persona modPersona, LocalDate fecha) {
        Reservacion reservacion = new Reservacion(modPersona, fecha);
        reservaciones[hotel][torre][piso][habitacion].add(reservacion);
    }//Final del metodo reservarHabitacion
    
}//Final de la clase Hoteles
