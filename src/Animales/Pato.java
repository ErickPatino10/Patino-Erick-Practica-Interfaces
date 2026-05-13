package Animales;

public class Pato extends Animal implements Nadador, Volador{
    public Pato(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void nadar() {
        System.out.println("El pato esta nadando");
    }

    @Override
    public void volar() {
        System.out.println("El pato esta voloando");

    }

    @Override
    public void mostarDatos() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Edad: "+getEdad());
    }

    @Override
    public void sonido() {
        System.out.println("CUAK CUAK");
    }

    @Override
    public void comer() {
        System.out.println("El pato esta comiendo");
    }
}
