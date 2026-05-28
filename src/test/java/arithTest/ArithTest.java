package arithTest;

import com.add.demo.endpoint.arith.service.ArithService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArithTest {
    @Test
    void add() {
        ArithService arithService = new ArithService();
        assertEquals(4, arithService.add(2, 2));
    }

    @Test
    void addThrowsIllegalArgumentException() {
        ArithService arithService = new ArithService();
        assertThrows(IllegalArgumentException.class, () -> {
            arithService.divide(-2, 2);
        });
    }

    @Test
    void addNullParameter() {
        ArithService arithService = new ArithService();
        assertThrows(IllegalArgumentException.class, () -> {
            arithService.add(null, 2);
        });
    }

    @Test
    void subtract() {
        ArithService arithService = new ArithService();
        assertEquals(4, arithService.subtract(6, 2));
    }

    @Test
    void multiply() {
        ArithService arithService = new ArithService();
        assertEquals(12, arithService.multiply(6, 2));
    }

    @Test
    void divide() {
        ArithService arithService = new ArithService();
        assertEquals(3, arithService.divide(6, 2));
    }
}
