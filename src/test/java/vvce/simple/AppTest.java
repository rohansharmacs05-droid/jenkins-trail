package vvce.simple;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

    App app = new App();

    @Test
    public void testAdd() {
        assertEquals(15, app.add(10, 5));
    }

    @Test
    public void testSub() {
        assertEquals(5, app.sub(10, 5));
    }
}