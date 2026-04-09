package Tests;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Filtro {

    public static List<String> filtrarPorLongitud(List<String> lista, int n) {
        // 1. Creamos la lista vacía donde guardaremos el resultado
        List<String> resultado = new ArrayList<>();

        // 2. Recorremos cada palabra de la lista original
        for (String palabra : lista) {
            // 3. Si la palabra tiene 'n' letras o más, nos la quedamos
            if (palabra.length() >= n) {
                resultado.add(palabra);
            }
        }

        // 4. Devolvemos la lista ya filtrada
        return resultado;
    }

    public static List<String> filtrar (List<String> lista, Predicate<String> predicado){
        //donde almacenamos el resultado
        List<String> resultado = new ArrayList<>();
        //recorremos el array
        //for-each: Por cada String palabra en lista
        for (String palabra : lista){
            //evaluamos, si palabra cumple con el predicado
            if (predicado.test(palabra)){
                //añadimos la palabra a la lista RESULTADO
                resultado.add(palabra);
            }
        }
        //devolvemos resultado
        return resultado;
    }
}