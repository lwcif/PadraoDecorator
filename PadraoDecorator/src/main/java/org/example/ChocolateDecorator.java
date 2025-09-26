package org.example;

// Decorator concreto
public class ChocolateDecorator extends CafeDecorator {

    public ChocolateDecorator(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String descricao() {
        return cafe.descricao() + " + Chocolate 🍫";
    }

    @Override
    public double preco() {
        return cafe.preco() + 3.0;
    }
}
