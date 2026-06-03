package Aula2905.brige;

public class ArCondicionado implements ControleRemoto{
    @Override
    public void ligar() {
        System.out.println("Ar ligado");
    }

    @Override
    public void delsigar() {
        System.out.println("Ar desligado");
    }

    @Override
    public void aumentar() {
        System.out.println("aumentar temperatudo");
    }

    @Override
    public void diminuir() {
        System.out.println("diminuir a temperatudo");
    }
}
