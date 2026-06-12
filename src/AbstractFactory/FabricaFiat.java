package AbstractFactory;

public class FabricaFiat implements FabricaDeCarro{
    @Override
    public CarroSedan criarCarroSedan() {
       // return new Siena();
        return null;
    }

    @Override
    public CarroPopular criarCarroPopular() {
        return new Palio();
    }
}
