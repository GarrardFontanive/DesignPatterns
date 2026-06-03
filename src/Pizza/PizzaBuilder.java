package Pizza;

public abstract class PizzaBuilder {
    protected Pizza pizza = new Pizza();
    public abstract void buildPreco();
    private int buildTamanho;
    private String sabor;
    private String adicionais;
    private double preco;
}
// fazer com intereface
