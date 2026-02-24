import model.Auto;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        List<Auto> autos = Arrays.asList(
                new Auto("Volkswagen", "Amarok", new BigDecimal(25000)),
            new Auto("Volkswagen", "Taos", new BigDecimal(32000)),
            new Auto("Chevrolet", "Onix", new BigDecimal(22000)),
            new Auto("Chevrolet", "Tracker", new BigDecimal(30000)),
                new Auto("Fiat", "Cronos", new BigDecimal(21000)),
            new Auto("Fiat", "Pulse", new BigDecimal(24000)),
            new Auto("Toyota", "Yaris", new BigDecimal(23000)),
                new Auto("Toyoya", "Corolla", new BigDecimal(28000)),
            new Auto("Renault", "Stepway", new BigDecimal(20000)),
            new Auto("Renault", "Duster", new BigDecimal(27000)),
            new Auto("Nissan", "Versa", new BigDecimal(25000))
        );

        System.out.println("1er Ejercicio");
        // 1. Ordenar la lista de vehiculos de precio menor a mayor e imprimir el resultado
        List<Auto> autosOrdenadosAscendente = autos.stream()
                                                    .sorted(Comparator.comparing(Auto::precio))
                                                    .toList();
        System.out.println(autosOrdenadosAscendente);

        System.out.println("2do Ejercicio");
        //2. Ordenar al mismo tiempo tanto por marca como por precios e imprimir el resultado
        List<Auto> autosOrdenadosMismoTiempo = autos.stream()
                .sorted(Comparator.comparing(Auto::precio))
                .sorted(Comparator.comparing(Auto::marca))
                .toList();
        System.out.println(autosOrdenadosMismoTiempo);

        System.out.println("3er Ejercicio");
        //3. Lista de vehiculos cuyo precio es menor a 23000
        BigDecimal limite = BigDecimal.valueOf(23000);
        List<Auto> autosPrecioMenorLimite = autos.stream()
                .filter(n -> n.precio().compareTo(limite) < 0) // El < 0 hace referencia a que el metodo compareTo devuelve -1 si es menor al limite
                .toList();
        System.out.println(autosPrecioMenorLimite);

        System.out.println("4to Ejercicio");
        //4. Filtrar vehiculos de marca Chevrolet y Volskwagen
        List<Auto> autosFiltradosMarca = autos.stream()
                .filter(n -> n.marca().equalsIgnoreCase("Chevrolet") || n.marca().equalsIgnoreCase("Volkswagen"))
                .toList();

        System.out.println(autosFiltradosMarca);

        System.out.println("5to Ejercicio");
        //5. Mostrar todos los autos cuyo modelo contenga al menos una letra 'a'
        List<Auto> autosFiltradosLetra = autos.stream()
                .filter(n -> n.modelo().contains("a"))
                .toList();

        System.out.println(autosFiltradosLetra);








    }
}
