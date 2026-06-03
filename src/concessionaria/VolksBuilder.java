package concessionaria;

public class VolksBuilder extends CarroBuilder{
    @Override
    public void buildPreco() {
        carro.setPreco(46000.00);
    }

    @Override
    public void buildDscMotor() {
        carro.setDscMotor("2.0");
    }

    @Override
    public void buildAnoDeFabricacao() {
        carro.setAnoDeFabricacao(1974);
    }

    @Override
    public void buildModelo() {
        carro.setModelo("Passat");
    }

    @Override
    public void buildMontadora() {
        carro.setMontadora("Volks - DaaaasAuto");
    }
}
