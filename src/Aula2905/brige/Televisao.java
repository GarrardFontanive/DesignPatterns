package Aula2905.brige;

public class Televisao implements ControleRemoto{
    @Override
    public void ligar() {
        System.out.println("Televisao Ligada");
    }

    @Override
    public void delsigar() {
        System.out.println("Televisao desligada");
    }

    @Override
    public void aumentar() {
        System.out.println("Volume da televisao aumentada");
    }

    @Override
    public void diminuir() {
        System.out.println("Volume da televisao diminuido");
    }
}
