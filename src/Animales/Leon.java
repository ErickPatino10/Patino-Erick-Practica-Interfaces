package Animales;

public class Leon extends Animal {
    public Leon(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void sonido() {
        System.out.println("el leon esta haciendo sonido");

    }

    @Override
    public void mostarDatos() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Edad: "+getEdad());

    }

    @Override
    public void comer() {
        System.out.println("El leon esta comiendo");
    }
}