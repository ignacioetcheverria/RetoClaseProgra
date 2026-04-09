package Tests;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

public class testFiltrar {

    @Test
    public void contieneO (){

        //creamos una lista de "Prueba" para darle al método
        List<String> prueba = Arrays.asList("sol", "mar", "montaña", "rio", "cielo");
        //pasamos la prueba al metodo, con el predicate y guardamos el resultado
        List<String> resultado = Filtro.filtrar(prueba, x -> x.contains("o"));
        //Evaluamos los resultados
        assertEquals(Arrays.asList("sol", "montaña", "rio", "cielo"), resultado);
    }

    @Test
    public void listaVacia(){
        //creamos una lista de prueba, en este caso vacía
        List<String> prueba = Arrays.asList();
        //Método
        List<String> resultado = Filtro.filtrar(prueba, x->true);
        //Evaluar resultados
        assertEquals(Arrays.asList(), resultado);
    }

    @Test
    public void unaCadena (){
        //creamos la lista de prueba, en este caso con una sola cadena
        List<String> prueba = Arrays.asList("sol");
        //Método
        List<String> resultado = Filtro.filtrar(prueba, x -> x.contains("o"));
        //evaluamos
        assertEquals(Arrays.asList("sol"), resultado);

    }

    @Test
    public void ningunaCumple(){
        //creamos la lista de prueba, en este caso ponemos varias palabras
        List<String> prueba = Arrays.asList("sol", "cielo", "montaña", "rio");
        //Método, que ninguna cumpla la condición
        List<String> resultado = Filtro.filtrar(prueba, x -> x.startsWith("n"));
        //evaluamos
        assertEquals(Arrays.asList(), resultado);
    }

    @Test
    public void todasCumplen(){
        //creamos la lista de prueba, varias palabras que cumplan la misma condicion
        List<String> prueba = Arrays.asList("montaña", "cielo", "playa", "llanura");
        //Método, que todas cumplan la condicion
        List<String> resultado = Filtro.filtrar(prueba, x-> x.length()>=4);
        //evaluamos
        assertEquals(Arrays.asList("montaña", "cielo", "playa", "llanura"), resultado);
    }

    @Test
    public void cadenasRepetidas(){
        //creamos la lista de prueba, con palabras repetidas
        List<String> prueba = Arrays.asList("sol", "montaña", "sol", "cielo", "rio");
        //método, filtrar las que sean cortas
        List<String> resultado = Filtro.filtrar(prueba, x -> x.length()<=3);
        //evaluamos
        assertEquals(Arrays.asList("sol", "sol", "rio"), resultado);
    }

    @Test
    public void distintaLongitud(){
        //creamos la lista de prueba
        List<String> prueba = Arrays.asList("montaña", "cielo", "rio", "sol", "playa", "llanura");
        //metodo
        List<String> resultado = Filtro.filtrar(prueba, x -> x. contains("o"));
        //evaluamos
        assertEquals(Arrays.asList("montaña", "cielo", "rio", "sol"), resultado);

    }
}
