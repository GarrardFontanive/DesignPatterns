package AbstractFactory;

public class FiestaSedan implements CarroSedan{
    @Override
    public void exibirInfoSedan() {
        System.out.println("Modelo: Fiesta Sedan\nFabrica: Ford\n" + "Categoria: Sedan");
    }
}
