package model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    public class ArticleTestCase{

        private Article articulo;

        @BeforeEach
        public void setUp() {
            articulo = new Article("Chorizo", 4, 2.50, 10.0);
        }

        @Test
        void getGrossAmountTest() {
            assertEquals(8.0, articulo.getGrossAmount(), 0.001);
        }

        @Test
        void getGrossAmountConCantidadCeroTest() {
            articulo.setCantidad(0);
            assertEquals(0.0, articulo.getGrossAmount(), 0.001);
        }
        @Test
        void getDiscountedAmountTest() {
            assertEquals(7.2, articulo.getDiscountedAmount(), 0.001);
        }

        @Test
        void getDiscountedAmountConCeroDescuentoTest() {
            articulo.setDescuento(0.0);
            assertEquals(8.0, articulo.getDiscountedAmount(), 0.001);
        }

        @Test
        void getDiscountedAmountConCienPorCientoDescuentoTest() {
            articulo.setDescuento(100.0);
            assertEquals(0.0, articulo.getDiscountedAmount(), 0.001);
        }
    }