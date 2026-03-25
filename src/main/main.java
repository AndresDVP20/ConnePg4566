/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import conexion.conexion;
import java.util.Scanner;

/**
 *
 * @author vasqu
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        conexion con=new conexion ();
        Scanner sc=new Scanner (System.in);
        /*
        System.out.println("Digite un nombre famoso : ");
        String nombre=sc.nextLine();
        con.insertardato(nombre);
        
        
       con.msotrarDatos();
        
        
        
        
        System.out.println("DIGITE EL ID A borrar :");
        
        int id=sc.nextInt();
        con.borrarDato(id);
        con.msotrarDatos();
        */
        
        con.msotrarDatos();
        System.out.println("ingrese id :");
        int id=sc.nextInt();
        System.out.println("ingrese el nuevo nombre :");
        String nombre=sc.next();
        con.actualizarDatos(nombre, id);
        con.msotrarDatos();
    }
    
}
