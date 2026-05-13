public class Pasante extends Empleado{
    public Pasante(String nombre, double sueldo) {
        super(nombre, sueldo);
    }

    @Override
    public double calcularPago() {
        return getSueldo();
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Sueldo: "+getSueldo());
        System.out.println("Pago: "+calcularPago());
    }
}
