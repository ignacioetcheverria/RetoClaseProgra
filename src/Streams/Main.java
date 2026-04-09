package Streams;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main (String[] args){

        List<String> prueba = Arrays.asList("montaña", "cielo", "rio", "playa", "sol");
        List<String> resultado = streams.filtrarporLongitud(prueba, 4);
        System.out.println(resultado);

        List<String> resultado2 = streams.filtrar(prueba, x -> x.length()>= 4);
        System.out.println(resultado2);
    }
}
