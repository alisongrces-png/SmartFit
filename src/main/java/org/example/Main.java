package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Membresia SmartFit🏋️");
        System.out.println("---------------------");
        //Objetivo:Crear un software que permita el ingreso de tu un usuario con nombre y contraseña
        // el ingreso de un usuario con nombre y contraseña que solo permita hasta tres inentos y si no logra
        //ingresar correctamente lo bloquee

        //1. Simulando los datos de BD
        String nombreGuardadoBD = "alisongrces04";
        String contraseñaGuardadaBD = "Antonella09032022";

        //2. Capturando los datos del usuario
        String azul = "\u001B[34m";


        //3. Comparar si los datos coinciden o no

        //4. Contador de opciones (Intentos)
        Integer contador = 0;
        while (contador < 3) {
            Scanner leerTeclado = new Scanner(System.in);
            System.out.println(azul + "1. Digita tu usuario en nuestra plataforma 😇");
            String nombreDigitado = leerTeclado.nextLine();
            System.out.println(azul + "Digita tu contraseña en nuestra plataforma 🔐");
            String contraseñaDigitada = leerTeclado.nextLine();
            if (nombreGuardadoBD.equals(nombreDigitado) && contraseñaGuardadaBD.equals(contraseñaDigitada)) {
                System.out.println("Bienvenido/a");
                break;
            } else {
                System.out.println("Lo siento,tu usuario y contraseña es incorrecto, intente nuevamente ");
                contador++;
            }


        }
    }
}



