/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

/*********************************************
 *Universidad Fidelitas                      *
 *Programacion Cliente/servidor concurrente  *
 *Autor: Juan Andrey Urena Chaves            *
 *Fecha: 11/02/2024                          *
 *                                           *
 *********************************************/

package com.mycompany.casopractico;

import java.util.Arrays;
import java.util.Scanner;
import java.time.LocalDate;


public class CasoPractico {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);   //Se declara el objeto scanner para poder obtener los input del usuario
        Hoteles hoteles = new Hoteles(); //Se declara el objeto hoteles
        Persona personaPrueba = new Persona();
        
        System.out.println(Arrays.toString(hoteles.getReservaciones()));
        boolean working = true;
        String menu = """ 
                      Menú de Opciones Cadena de Hoteles Continental
                      1 - Listar todos los hoteles de la cadena
                      2 - Listar todas las habitaciones disponibles por hotel (Submenú #1)
                      3 - Registrar reservación a una persona automáticamente
                      4 - Registrar reservación a una persona manualmente
                      9 - Salir
                      Ingrese la opcion: 
                      """;
        while(working){
            System.out.println(menu);
            String inputUserMenu = scanner.nextLine();
            
            //Opcion 1 del menu
            if("1".equals(inputUserMenu)){
                System.out.println("Lista de hoteles\n" + Arrays.toString(hoteles.getNombres()));
            }//Final del condicional if opcion 1
            
            //Opcion 2 del menu
            if("2".equals(inputUserMenu)){
                System.out.println("""
                                   1 - Listar Hotel Continental de New York
                                   2 - Listar Hotel Continental de Roma
                                   3 - Listar Hotel Continental de Marruecos
                                   4 - Listar Hotel Continental de Osaka Tokyo
                                   5 - Listar todos los hoteles
                                   6 - Salir
                                   Ingrese la opcion: 
                                   """);
                int inputUserSubMenu1 = scanner.nextInt();
                if(inputUserSubMenu1 == 5){
                    hoteles.mostrarHabitacionesHoteles();
                }else{
                    hoteles.mostrarHabitacionesDisponibles(inputUserSubMenu1 - 1);//Mostrará las habitaciones disponibles para el hotel correspondiente
                }
                if(inputUserSubMenu1 == 6){
                    break;
                }
            }//Final del condicional if opcion 2
            
            //Opcion 3 del menu
            if("3".equals(inputUserMenu)){
                LocalDate localDate = LocalDate.now();
                hoteles.reservarHabitacion(0, 0, 0, 0, personaPrueba, localDate);
                hoteles.reservarHabitacion(0, 0, 0, 1, personaPrueba, localDate);
                hoteles.reservarHabitacion(0, 0, 0, 2, personaPrueba, localDate);
            }//Final del condicional if opcion 3
            
            //Opcion 4 del menu
            if("4".equals(inputUserMenu)){
                System.out.println("Reservacion manual");
                
                //Consulta para la reserva
                System.out.println("En cual hotel desea reservar: ");
                int numeroHotel = scanner.nextInt();
                System.out.println("En cual torre desea reservar: ");
                int numeroTorreHotel = scanner.nextInt();
                System.out.println("En cual piso desea reservar: ");
                int numeroPiso = scanner.nextInt();
                System.out.println("En cual habitacion desea reservar: ");
                int numeroHabitacion = scanner.nextInt();
                LocalDate fechaActual = LocalDate.now();
                
                //Consulta datos de la persona
                System.out.println("Nombre de la persona: ");
                String inputNombre = scanner.nextLine();
                System.out.println("Primer apellido de la persona: ");
                String apellido1 = scanner.nextLine();
                System.out.println("Segundo apellido de la persona: ");
                String apellido2 = scanner.nextLine();
                System.out.println("Cedula de la persona: ");
                String cedula = scanner.nextLine();
                System.out.println("Nacionalidad de la persona: ");                
                String nacionalidad = scanner.nextLine();          
                System.out.println("Número telefonico de la persona: "); 
                String numeroTelefonico = scanner.nextLine();
                System.out.println("Correo electrónico de la persona: ");
                String correoElectronico = scanner.nextLine();
                Persona persona = new Persona(inputNombre, apellido1, apellido2, cedula, nacionalidad, numeroTelefonico, correoElectronico);
                hoteles.reservarHabitacion(numeroHotel, numeroTorreHotel, numeroPiso, numeroHabitacion, persona, fechaActual);
            }//Final del condicional if opcion 4
            
            if("9".equals(inputUserMenu)){
                break;
            }
            
        }//Final del bucle while(working)
        
    }//Final de la clase main
    
}//Final de la clase CasoPractico
