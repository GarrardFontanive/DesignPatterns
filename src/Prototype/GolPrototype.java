package Prototype;

public class GolPrototype extends CarroPrototype{
    protected GolPrototype(GolPrototype golPrototype) {
    //    this.valorCompra = GolPrototype.getValorCompra();
    }

    public GolPrototype() {
        valorCompra = 0.0;
    }

    @Override
    public String exibirInfo() {
        return "Modelo: Fista" + getValorCompra();
    }
    @Override
    public CarroPrototype clonar() {
        return new GolPrototype(this);
    }
}
