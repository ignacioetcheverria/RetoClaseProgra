package Streams;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class streams {

    public static List<String> filtrarporLongitud(List<String> lista, int n){
        return lista.stream()
                .filter(cadena -> cadena.length() >= n)
                .collect(Collectors.toList());
    }

    public static List<String> filtrar (List<String> lista, Predicate<String> predicado){
        return lista.stream()
                .filter(predicado)
                .collect(Collectors.toList());

    }

}
