package Animales;

public abstract class Animal {
    private String nombre;
    private int edad;


    public Animal(String nombre, int edad) {
       setNombre(nombre);
       setEdad(edad);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    abstract public void sonido();
    abstract public void mostarDatos();
    abstract public void comer();
}
