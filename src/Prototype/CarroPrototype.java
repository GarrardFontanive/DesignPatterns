package Prototype;

public abstract class CarroPrototype {
    protected double valorCompra;
    abstract String exibirInfo();
    abstract CarroPrototype clonar();
    double getValorCompra(){
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }
}
