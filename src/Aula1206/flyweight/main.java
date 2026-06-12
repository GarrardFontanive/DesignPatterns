package Aula1206.flyweight;

public class main {
    public static void main (String[] args) {
        Cafeteira cafeteira = new Cafeteira();

        cafeteira.fazerPedido("Cappuccino ", 1);
        cafeteira.fazerPedido("Cappuccino ", 2);
        cafeteira.fazerPedido("Espresso ", 3);
        cafeteira.fazerPedido("Cappuccino ", 4);
        cafeteira.fazerPedido("com leite ", 5);

        System.out.println("Total de sabores feitos: " + CafeFactory.getTotalSaboresFeitos());
    }
}
