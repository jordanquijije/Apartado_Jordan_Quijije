package Biblioteca;

import java.util.Scanner;

public class VentaCine {
    static void tituloentradas(){
        System.out.println("EnTrada al cine-ESPE");
       


    }
    static double precio(Scanner sc ){
        System.out.println("Ingrese cuantas personas vaan a ingrear al cine");
        int entradas = sc.nextInt();
        
            return entradas*4;

        }

    }

