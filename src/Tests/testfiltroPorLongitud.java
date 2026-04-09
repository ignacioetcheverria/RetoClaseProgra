package Tests;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

public class testfiltroPorLongitud {

        @Test
        public void testListaVacia() {
            // 1. Preparar datos
            // Crea una lista de entrada vacía usando Arrays.asList()
            List<String> vacia = Arrays.asList();
            // Crea una lista 'esperada' (que obviamente también será vacía)
            List<String> esperada = Arrays.asList();


            // 2. Ejecutar
            // Llama al método (imaginemos que la clase principal se llama Filtro)
            // Pasándole tu lista de entrada y cualquier número (ej. 4)
            List<String> resultado =  Filtro.filtrarPorLongitud (vacia, 4);


            // 3. Comprobar
            // Usa assertEquals(esperado, obtenido)
            assertEquals(esperada, resultado);
            // (En JUnit, assertEquals también funciona perfectamente para comparar Listas enteras)
        }

        @Test
        public void unaCadena(){

            //Hay que pasarle al metodo una lista con una sola cadena
            List<String> unaCadena = Arrays.asList("sol");
            //Le pedimos al metodo que filtre cadenas con 4 palabras o mas
            List<String> resultado = Filtro.filtrarPorLongitud(unaCadena, 4);
            //Comprobamos
            assertEquals(Arrays.asList(), resultado);

        }

        @Test
        public void ningunaCumple(){
            List<String> cortas = Arrays.asList("sol", "mar", "rio");
            List<String> resultado = Filtro.filtrarPorLongitud(cortas, 5);
            assertEquals(Arrays.asList(), resultado);
        }

        @Test
        public void todasCumplen(){
            List<String> largas = Arrays.asList("montaña", "cielo", "playa");
            List<String> resultado = Filtro.filtrarPorLongitud(largas, 5);
            assertEquals(Arrays.asList("montaña", "cielo", "playa"), resultado);
        }

        @Test
        public void Repetidas(){
            List<String> repeticion = Arrays.asList("mar", "sol", "sol", "rio");
            List<String> resultado = Filtro.filtrarPorLongitud(repeticion, 3);
            assertEquals(Arrays.asList("mar", "sol", "sol", "rio"), resultado);
        }

        @Test
        public void distintaLongitud(){
            List<String> distintas = Arrays.asList("mar", "cielo", "montaña", "rio", "playa", "sol");
            List<String> resultado = Filtro.filtrarPorLongitud(distintas, 4);
            assertEquals(Arrays.asList("cielo", "montaña", "playa"), resultado);
        }
}
