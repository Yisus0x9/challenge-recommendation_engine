import java.util.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        // Reto para el desarrollador:
        // 1. Implementar la función 'recomendarProductos' que, dado un historial de compras y un producto de entrada,
        //    devuelva una lista de productos recomendados basados en la frecuencia con la que aparecen
        //    en el historial de compras junto con productos de la misma categoría.
        // 2. La función debe manejar el caso en que no se encuentre la categoría del producto de entrada.
        // 3. La función debe evitar recomendar el producto de entrada.
        // 4. Escribir pruebas unitarias para verificar la correcta funcionalidad de la función 'recomendarProductos'.

        List<String> productos = Arrays.asList("Camiseta", "Pantalón", "Zapatos", "Gorra", "Calcetines");
        List<String> categorias = Arrays.asList("Ropa", "Ropa", "Calzado", "Accesorios", "Ropa");
        List<List<String>> historialCompras = Arrays.asList(
                Arrays.asList("Usuario1", "Camiseta", "Pantalón"),
                Arrays.asList("Usuario2", "Zapatos", "Gorra"),
                Arrays.asList("Usuario1", "Calcetines", "Pantalón"),
                Arrays.asList("Usuario3", "Camiseta", "Gorra"),
                Arrays.asList("Usuario2", "Calcetines")
        );

        String productoEntrada = "Pantalón";

        HashMap<String,String> store = mergeProductsWhitCategories(productos,categorias);
        Set<String> productosRecomendados = recomendarProductos(productoEntrada,store, historialCompras);

        System.out.println("Productos recomendados para " + productoEntrada + ":");
        if (productosRecomendados != null) {
            for (String producto : productosRecomendados) {
                System.out.println("- " + producto);
            }
        } else {
            System.out.println("No se encontraron recomendaciones.");
        }
    }

    public static Set<String> recomendarProductos(String productoEntrada, HashMap<String,String> store, List<List<String>> historialCompras) {
        //Se valida que el producto este en el store, asi se garantiza que existe una categoría existente asociada
        Set<String> recomendados = new HashSet<>();
        if(store.containsKey(productoEntrada)) {
            addProductsByHistory(historialCompras,productoEntrada,recomendados);
            addProductsByCategory(store,productoEntrada,recomendados);
             return  recomendados;
        }
        return null; // Devolver null si no hay
    }

    public static void addProductsByCategory(HashMap<String,String> store,String productoEntrada,Set<String> recomendados) {
        String category=store.get(productoEntrada);
        store.forEach((k,v)->{
                    //Agregar productos recomendados por categoría
                    if(v.equals(category) && !k.equals(productoEntrada)) {
                        recomendados.add(k);
                    }
                }
        );
    }

    public static void addProductsByHistory(List<List<String>> historialCompras,String productoEntrada,Set<String> recomendados) {
        historialCompras.forEach(h->{
            if(h.contains(productoEntrada)) {
                recomendados.addAll(h.stream().filter(s -> (!s.equals(productoEntrada) && !s.contains("Usuario"))).toList());
            }
        });
    }

    public static HashMap<String,String> mergeProductsWhitCategories(List<String> productos, List<String> categorias) {
        HashMap<String,String> merged = new HashMap<>();
        for (int i = 0; i < productos.size(); i++) {
            merged.put(productos.get(i), categorias.get(i));
        }
        return merged;
    }
}