public abstract class Empleado {
    protected String nombre;
    private double sueldo;


    public Empleado(String nombre, double sueldo) {
        setNombre(nombre);
        setSueldo(sueldo);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    abstract public double calcularPago();
    abstract public void mostrarDatos();
}
