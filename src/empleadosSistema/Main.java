//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Gerente g1 = new Gerente("Erick",6789);
    Desarrollador d1 = new Desarrollador("Jose",6890);
    Pasante p1 = new Pasante("Marco",567);

    g1.mostrarDatos();
    System.out.println();
    d1.mostrarDatos();
    System.out.println();
    p1.mostrarDatos();
}
