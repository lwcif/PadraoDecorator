package org.example;

public class Main {
    public static void main(String[] args) {
        Cafe cafeSimples = new CafeSimples();
        System.out.println(cafeSimples.descricao() + " = R$ " + cafeSimples.preco());

        Cafe cafeComLeite = new LeiteDecorator(new CafeSimples());
        System.out.println(cafeComLeite.descricao() + " = R$ " + cafeComLeite.preco());

        Cafe cafeComChocolate = new ChocolateDecorator(new CafeSimples());
        System.out.println(cafeComChocolate.descricao() + " = R$ " + cafeComChocolate.preco());

        Cafe cafeCompleto = new ChocolateDecorator(new LeiteDecorator(new CafeSimples()));
        System.out.println(cafeCompleto.descricao() + " = R$ " + cafeCompleto.preco());
    }
}
