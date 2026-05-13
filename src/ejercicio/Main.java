package ejercicio;

import java.util.Scanner;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Ingrese la edad: ");
                int edad = sc.nextInt();

                if (edad >= 0) {
                    new practica1(edad).mostrarDatos();
                    break;
                }

            } catch (Exception e) {
                sc.nextLine();
            }
        }
    }
}
