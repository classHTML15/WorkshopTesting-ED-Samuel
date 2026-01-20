package es.fplumara.dam1.workshoptesting.core.calculator;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;


public class CalculatorTest {



    @Test
    public void testeoCalculator() {
        /*Calculator calculator = new Calculator();*/
        int suma = 8 +5;
        assertEquals(13, suma, "Resultado incorrecto");
    }

    @ParameterizedTest
    @CsvSource({
            "3, 3, 6",
            "2,9,11",
            "10,6,16"
    })

    public void sumaParametrizada(int a, int b, int expectedResult) {
        int result= a +b;
        assertEquals(expectedResult, result, "Resultado incorrecto");
    }

    private static Calculator calculator;

    @BeforeAll
    public static void setUp() {
        Calculator calculator = new Calculator();
    }

    @Test
    public void divisionPorCero() {
        Calculator calculator = new Calculator();
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(4,0);
        });
        assertEquals("Division por zero no puede ser posible", error.getMessage());
    }
}
