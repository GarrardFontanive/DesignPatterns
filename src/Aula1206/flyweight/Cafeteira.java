package Aula1206.flyweight;

import java.util.HashMap;
import java.util.Map;

public class Cafeteira {
    private Map<Integer, Cafe> cafes = new HashMap<>();

    public void fazerPedido(String sabor, int mesa) {
        Cafe cafe = CafeFactory.getSaborCafe(sabor);
        this.cafes.put(mesa, cafe);
        System.out.println("Sabor do cafe da mesa " + mesa + ": " + cafe.getSabor());
    }
}
