package Animales;

public class Aguila extends Animal implements Volador {
    public Aguila(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void sonido() {
        System.out.println("el agiula esta haciendo sonido");
    }

    @Override
    public void volar() {
        System.out.println("El aguila vuela por las montañas");
    }

    @Override
    public void mostarDatos() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Edad: "+getEdad());
    }

    @Override
    public void comer() {
        System.out.println("El aguila esta comiendo");
    }
}
