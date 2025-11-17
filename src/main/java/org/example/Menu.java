package org.example;

import conexion.Libro;

import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    Libro libro = new Libro();
    public void Mostrarmenu() {
        int opcion;
        do{
            System.out.println("1.Ingresar libro");
            System.out.println("2.Mostrar libro");
            System.out.println("3.Actualizar libro");
            System.out.println("4.Eliminar libro");
            System.out.println("6.Salir");
            System.out.println("Ingrese una opcion:");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch(opcion){
                case 1:
                    libro.InsertarLibros();
                    break;
                case 2:
                    libro.MostrarLibros();
                    break;
                case 3:
                    libro.ActualizarLibro();
                    break;
                case 4:
                    libro.EliminarLibro();
                    break;
                case 5:
                    System.out.println("Salir");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        }while(opcion!=5);
        scanner.close();
    }
}
