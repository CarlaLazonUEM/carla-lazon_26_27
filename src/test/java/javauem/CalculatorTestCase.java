package javauem;

import org.example.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTestCase {
    public Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    void multiplyTest() {
        assertEquals(10, calculator.multiply(2, 5));
        assertEquals(0, calculator.multiply(8, 0));
        assertEquals(-8, calculator.multiply(-2, 4));
    }

    @Test
    void concatTest() {
        assertEquals("HolaUsuario", calculator.concat("Hola", "Usuario"));
        assertEquals("empty", calculator.concat(null, "Usuario"));
    }

    @Test
    void sumTest() {
        assertEquals(4.0, calculator.sum(3.0, 1.0));
        assertEquals(-2.0, calculator.sum(2.0, -4.0));
    }

    @Test
    void discountTest() {
        assertEquals(90.0, calculator.discount(100.0, 10.0), 0.001);
        assertEquals(100.0, calculator.discount(100.0, 0.0), 0.001);
        assertEquals(0.0, calculator.discount(100.0, 100.0), 0.001);
        assertThrows(IllegalArgumentException.class, () -> calculator.discount(100.0, -5.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.discount(100.0, 105.0));
    }

    @Test
    void calculateTotalTest() {
        assertEquals(10.0, calculator.calculateTotal(List.of(2.5, 3.5, 4.0)));
        assertEquals(0.0, calculator.calculateTotal(List.of()));
    }
}