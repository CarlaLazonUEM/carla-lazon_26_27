
package model;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTestCase {

    private Orden orden;

    @BeforeEach
    public void setUp() {
        orden = new Orden();
        orden.getListaProductos().add(new Article("1", 1, 10.0, 1));
    }

    @Test
    void getGrossTotalTest() {
        assertEquals(10.0, orden.getGrossTotal(), 0.001);
    }

    @Test
    void getGrossTotalListaVaciaTest() {
        orden.setListaProductos(new ArrayList<>());
        assertEquals(0.0, orden.getGrossTotal(), 0.001);
    }

    @Test
    void getGrossTotalListaNullTest() {
        orden.setListaProductos(null);
        assertEquals(0.0, orden.getGrossTotal(), 0.001);
    }

    @Test
    void getDiscountedTotalTest() {
        assertEquals(8.0, orden.getDiscountedTotal(20.0), 0.001);
    }

    @Test
    void getDiscountedTotalSinDescuentoTest() {
        assertEquals(10.0, orden.getDiscountedTotal(0.0), 0.001);
    }
}