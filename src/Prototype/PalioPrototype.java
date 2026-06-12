package Prototype;

public class PalioPrototype extends CarroPrototype{
    protected PalioPrototype(PalioPrototype palioPrototype) {
        this.valorCompra = palioPrototype.getValorCompra();
    }

    public PalioPrototype() {
        valorCompra = 0.0;
    }

    @Override
    public String exibirInfo() {
        return "Modelo: Fista" + getValorCompra();
    }
    @Override
    public CarroPrototype clonar() {
        //return new FiestaPrototype(this);
        return null;
    }
}
