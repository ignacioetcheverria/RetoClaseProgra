package Recursivo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {

    public static void main (String[] args){

        List<String> prueba = Arrays.asList("hola", "adios", "montaña", "sol", "rio");
        List<String> resultado = filtrarporLongitud(prueba, 4);
        System.out.println(resultado);

        List<String> resultado2 = filtrar(prueba, x -> x.length()>=4);
        System.out.println(resultado2);

    }

    public static List<String> filtrarporLongitud(List<String> lista, int n){
        List<String> resultado = new ArrayList<>();
        if (lista.isEmpty()){
            return resultado;
        }
        String primerElemento = lista.get(0);
        if (primerElemento.length()>= n){
            resultado.add(primerElemento);
        }
        List<String> restoLista = lista.subList(1, lista.size());
        resultado.addAll(filtrarporLongitud(restoLista, n));
        return resultado;
    }

    public static List<String> filtrar (List<String> lista, Predicate<String> predicado){
        List<String> resultado = new ArrayList<>();
        if (lista.isEmpty()){
            return resultado;
        }
        String primerElemento = lista.get(0);
        if (predicado.test(primerElemento)){
            resultado.add(primerElemento);
        }
        List<String> restoLista = lista.subList(1, lista.size());
        resultado.addAll(filtrar(restoLista, predicado));
        return resultado;
    }
}
