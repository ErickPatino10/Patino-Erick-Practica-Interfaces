package Animales;

public class Main {
    void main(){
        Aguila a1 = new Aguila("Falco",13);
        Leon l1 = new Leon("Simba",5);
        Pinguino p1 = new Pinguino("Skipper",14);

        Pato pato = new Pato("Donald",23);
        a1.mostarDatos();
        a1.sonido();
        a1.comer();
        System.out.println();

        l1.mostarDatos();
        l1.sonido();
        l1.comer();
        System.out.println();

        p1.mostarDatos();
        p1.sonido();
        p1.nadar();
        p1.comer();

        System.out.println();
        pato.mostarDatos();
        pato.sonido();
        pato.volar();
        pato.nadar();
        pato.comer();

    }
}
