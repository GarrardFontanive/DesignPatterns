package Aula2905.brige;

public class Main {
    public static void main(String[] args) {
        ControleRemoto cA = new ControleRemotoComDispositivo(new ArCondicionado());
        ControleRemoto cT = new ControleRemotoComDispositivo(new Televisao());

        cA.ligar();
        cA.aumentar();

        cT.ligar();
        cT.diminuir();

    }
}
