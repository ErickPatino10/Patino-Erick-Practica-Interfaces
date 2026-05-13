public class Desarrollador extends Empleado implements Bonificable{

    public Desarrollador(String nombre, double sueldo) {
        super(nombre, sueldo);
    }

    @Override
    public double calcularPago() {
        return getSueldo()+calcularBono();
    }

    @Override
    public double calcularBono() {
        return getSueldo() * 0.10;
    }


    @Override
    public void mostrarDatos() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Sueldo: "+getSueldo());
        System.out.println("Pago: "+calcularPago());
        System.out.println("Bono: "+calcularBono());
    }
}
