package ua.lpnu.hello;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {
    @Test
    public void BasicAddition() {
        assertEquals(5, App.add(2, 3));
    }

    @Test
    public void Greeting() {
        assertEquals("Hello, World!", new App().greeting());
    }
}
