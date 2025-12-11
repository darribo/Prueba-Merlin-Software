package es.merlinsoftware;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;

public class SortingScoresTest {

        @Test
        public void testHappyPath() {
                List<ProductSales> productSales = new ArrayList<>();
                productSales.add(new ProductSales(1L, 10000.0));
                productSales.add(new ProductSales(2L, 50000.0));
                productSales.add(new ProductSales(3L, 100000.0));
                productSales.add(new ProductSales(4L, 75000.0));


                List<ProductStock> productStock = new ArrayList<>();
                productStock.add(new ProductStock(1L, 100000L));
                productStock.add(new ProductStock(2L, 400000L));
                productStock.add(new ProductStock(3L, 200000L));
                productStock.add(new ProductStock(4L, 300000L));


                Long[] expectedResult = {2L, 4L, 3L, 1L};

                Assert.assertArrayEquals(Solution.sortProductsByScores(50, 50, productStock, productSales).toArray(),
                        expectedResult);
        }

        @Test
        public void testDifferentWeights() {

                List<ProductSales> sales = Arrays.asList(
                        new ProductSales(1L, 10000.0),
                        new ProductSales(2L, 50000.0),
                        new ProductSales(3L, 100000.0)
                );

                List<ProductStock> stock = Arrays.asList(
                        new ProductStock(1L, 500000L),
                        new ProductStock(2L, 300000L),
                        new ProductStock(3L, 200000L)
                );

                //Más peso en stock
                Long[] expected1 = {1L, 2L, 3L};

                Assert.assertArrayEquals(
                        Solution.sortProductsByScores(80, 20, stock, sales).toArray(),
                        expected1
                );

                //Más peso en ventas
                Long[] expected2 = {3L, 1L, 2L};

                Assert.assertArrayEquals(
                        Solution.sortProductsByScores(20, 80, stock, sales).toArray(),
                        expected2
                );


                //Peso repartido
                Long[] expected3 = {1L, 2L, 3L};

                Assert.assertArrayEquals(
                        Solution.sortProductsByScores(50, 50, stock, sales).toArray(),
                        expected3
                );
        }

        @Test
        public void testAccumulationScore() {

                List<ProductSales> sales = Arrays.asList(
                        new ProductSales(1L, 40.0),
                        new ProductSales(2L, 30.0)
                );

                List<ProductStock> stock = Arrays.asList(
                        new ProductStock(2L, 30L)
                );

                Long[] expected = {2L, 1L};

                Assert.assertArrayEquals(
                        Solution.sortProductsByScores(50, 50, stock, sales).toArray(),
                        expected
                );

        }

        @Test(expected = IllegalArgumentException.class)
        public void testNegativeStockWeightThrowsException() {
                Solution.sortProductsByScores(-10, 110, new ArrayList<>(), new ArrayList<>());
        }

        @Test(expected = IllegalArgumentException.class)
        public void testNegativeSalesWeightThrowsException() {
                Solution.sortProductsByScores(50, -5, new ArrayList<>(), new ArrayList<>());
        }

        @Test(expected = IllegalArgumentException.class)
        public void testWeightsDoNotSum100ThrowsException() {
                Solution.sortProductsByScores(30, 30, new ArrayList<>(), new ArrayList<>());
        }

        @Test
        public void testNullSalesList() {
                List<ProductStock> stock = Arrays.asList(
                        new ProductStock(1L, 100L),
                        new ProductStock(2L, 50L)
                );

                Long[] expected = {1L, 2L};

                Assert.assertArrayEquals(
                        Solution.sortProductsByScores(100, 0, stock, null).toArray(),
                        expected
                );
        }

        @Test
        public void testNullStockList() {
                List<ProductSales> sales = Arrays.asList(
                        new ProductSales(1L, 100.0),
                        new ProductSales(2L, 200.0)
                );

                Long[] expected = {2L, 1L};

                Assert.assertArrayEquals(
                        Solution.sortProductsByScores(0, 100, null, sales).toArray(),
                        expected
                );
        }

        @Test
        public void testBothListsEmpty() {
                Long[] expected = {};

                Assert.assertArrayEquals(
                        Solution.sortProductsByScores(50, 50, null, null).toArray(),
                        expected
                );
        }
}
