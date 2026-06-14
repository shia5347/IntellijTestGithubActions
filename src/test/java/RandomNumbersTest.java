import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
public class RandomNumbersTest {

    @Test
    void testEvenGood() {
        NumbersDeterminer numbersDeterminer = new NumbersDeterminer();

        Assertions.assertEquals(true,numbersDeterminer.even(6));
    }

    @Test
    void testEvenBad() {
        final NumbersDeterminer numbersDeterminer = new NumbersDeterminer();

        assertThrows(NumberFormatException.class,() -> numbersDeterminer.even(-6));
    }

    @Test
    void testEvenBoundary() {
       final NumbersDeterminer numbersDeterminer = new NumbersDeterminer();
       Assertions.assertEquals(true,numbersDeterminer.even(100));
    }
}
