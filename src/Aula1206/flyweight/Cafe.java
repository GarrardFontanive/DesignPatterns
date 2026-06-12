package Aula1206.flyweight;

public class Cafe {
    private String sabor;
    private int preco;

    public Cafe (String sabor, int preco) {
        this.sabor = sabor;
        this.preco = preco;
    }

    public String getSabor() {
        return this.sabor;
    }

    public int getPreco() {
        return this.preco;
    }

}
