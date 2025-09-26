package org.example;

// Decorator concreto
public class LeiteDecorator extends CafeDecorator {

    public LeiteDecorator(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String descricao() {
        return cafe.descricao() + " + Leite 🥛";
    }

    @Override
    public double preco() {
        return cafe.preco() + 2.0;
    }
}
