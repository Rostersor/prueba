package vista;

import modelo.Fraccion;

public class Principal {

    public static void main(String[] args) {
        
        System.out.println("Titulo");
        
        
        Fraccion f1 = new Fraccion();
        f1.numerador = 3;
        f1.denominador = 5;
        f1.tipoFraccion = "propia";

        System.out.println(f1.numerador);
        System.out.println(f1.denominador);
        System.out.println(f1.tipoFraccion);
        System.out.println("----------------");

        Fraccion tmp = f1;
        System.out.println(tmp.numerador);
        System.out.println(tmp.denominador);
        System.out.println(tmp.tipoFraccion);
        
        Fraccion f2 = new Fraccion();
        f2.numerador = 10;
        f2.denominador = 5;
        f2.tipoFraccion = "impropia";

        System.out.println(f2.numerador);
        System.out.println(f2.denominador);
        System.out.println(f2.tipoFraccion);
        System.out.println("----------------");
        System.out.println(f2);

    }
}
