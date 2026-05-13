package Animales;

public class Pinguino extends Animal implements Nadador {
    public Pinguino(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void sonido() {
        System.out.println("el Pinguino esta haciendo sonido");

    }

    @Override
    public void mostarDatos() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Edad: "+getEdad());
    }
    @Override
    public void nadar() {
        System.out.println("El pinguino esta nadando");
    }
    @Override
    public void comer() {
        System.out.println("El pinguino esta comiendo");
    }
}