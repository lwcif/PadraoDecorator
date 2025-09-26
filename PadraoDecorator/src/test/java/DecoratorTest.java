package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DecoratorTest {

    @Test
    void testCafeSimples() {
        Cafe cafe = new CafeSimples();
        assertEquals("Café simples", cafe.descricao());
        assertEquals(5.0, cafe.preco());
    }

    @Test
    void testCafeComLeite() {
        Cafe cafe = new LeiteDecorator(new CafeSimples());
        assertEquals("Café simples + Leite 🥛", cafe.descricao());
        assertEquals(7.0, cafe.preco());
    }

    @Test
    void testCafeComChocolate() {
        Cafe cafe = new ChocolateDecorator(new CafeSimples());
        assertEquals("Café simples + Chocolate 🍫", cafe.descricao());
        assertEquals(8.0, cafe.preco());
    }

    @Test
    void testCafeCompleto() {
        Cafe cafe = new ChocolateDecorator(new LeiteDecorator(new CafeSimples()));
        assertEquals("Café simples + Leite 🥛 + Chocolate 🍫", cafe.descricao());
        assertEquals(10.0, cafe.preco());
    }
}
