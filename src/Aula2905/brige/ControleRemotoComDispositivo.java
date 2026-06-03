package Aula2905.brige;

public class ControleRemotoComDispositivo implements ControleRemoto{
    private ControleRemoto controleRemoto;

    public ControleRemotoComDispositivo(ControleRemoto dispositivo) {
        this.controleRemoto = dispositivo;
    }

    @Override
    public void ligar() {
        controleRemoto.ligar();
    }

    @Override
    public void delsigar() {
        controleRemoto.delsigar();
    }

    @Override
    public void aumentar() {
        controleRemoto.aumentar();
    }

    @Override
    public void diminuir() {
        controleRemoto.diminuir();
    }
}
