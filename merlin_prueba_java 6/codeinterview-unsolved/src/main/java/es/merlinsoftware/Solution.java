package es.merlinsoftware;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;

public class Solution {

    /**
     * Ordena los productos de mayor a menor en función de un valor ponderado basado en su stock disponible y sus ventas en las últimas 72 horas
     * 
     * @param stockWeight peso del stock disponible
     * @param salesWeight peso de las ventas
     * @param productsStockInformation lista de información de stock para cada producto
     * @param productsSalesInformation lista de información de ventas para cada producto
     * @return lista de IDs de producto ordenados de mayor a menor en función del valor ponderado
     */
    public static List<Long> sortProductsByScores(int stockWeight, int salesWeight,
                                                  List<ProductStock> productsStockInformation,
                                                  List<ProductSales> productsSalesInformation) {
        

                                                    
        //Se comprueba que los pesos no sean negativos.
        if (stockWeight < 0 || salesWeight < 0 ){
            throw new IllegalArgumentException("El valor de los pesos no puede ser negativo");
        }

        //Para que la ponderación basada en porcentajes tenga sentido, se comprueba que su suma sea de 100.
        if(stockWeight + salesWeight != 100){
            throw new IllegalArgumentException("La suma de los pesos debe ser de 100");
        }

        //Si alguna de las listas es nula se trata como vacía.
        if (productsStockInformation == null) {
            productsStockInformation = new ArrayList<>();
        }

        if (productsSalesInformation == null) {
            productsSalesInformation = new ArrayList<>();
        }

        //Se almacenan los datos en un mapa (id de producto: valor ponderado)
        Map<Long, Double> productScores = new HashMap<>();

        double wStock = stockWeight / 100.0;
        double wSales = salesWeight / 100.0;

        //Se recorre la lista de información de stock calculando su puntuación ponderada.
        //En caso de que algún producto aparezca varias veces, se acumula su puntuación.
        for(ProductStock p : productsStockInformation){
            double score = p.getAvailableStock() * wStock;
            productScores.merge(p.getProductId(), score, Double::sum);
        }

        //Se recorre la lista de ventas con la misma lógica.
        for (ProductSales p : productsSalesInformation) {
            double score = p.getSalesAmount() * wSales;
            productScores.merge(p.getProductId(), score, Double::sum);
        }

        //Se ordena de forma descendente en función del valor ponderado y se devuelve la lista de ids ordenada.
        return productScores.entrySet()
            .stream()
            .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }

}
