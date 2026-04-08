/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import conexion.conexion;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        conexion con = new conexion();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Insertar dato");
            System.out.println("2. Mostrar datos");
            System.out.println("3. Borrar dato");
            System.out.println("4. Actualizar dato");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Digite un nombre famoso: ");
                    String nombre = sc.nextLine();
                    con.insertardato(nombre);
                    break;

                case 2:
                    con.msotrarDatos();
                    break;

                case 3:
                    con.msotrarDatos();
                    System.out.print("Digite el ID a borrar: ");
                    int idBorrar = sc.nextInt();
                    con.borrarDato(idBorrar);
                    System.out.println("Dato borrado.");
                    break;

                case 4:
                    con.msotrarDatos();
                    System.out.print("Ingrese el ID a actualizar: ");
                    int idActualizar = sc.nextInt();
                    System.out.print("Ingrese el nuevo nombre: ");
                    String nuevoNombre = sc.next();
                    con.actualizarDatos(nuevoNombre, idActualizar);
                    System.out.println("Dato actualizado.");
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
