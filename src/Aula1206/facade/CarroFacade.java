package Aula1206.facade;

public class CarroFacade {
    CarroModelo modelo;
    CarroMotor motor;
    CarroMarca marca;
    CarroCor cor;

    public CarroFacade(){
        modelo = new CarroModelo();
        motor = new CarroMotor();
        marca = new CarroMarca();
        cor = new CarroCor();
    }

    public void construirCarroCompleto(String modelo, String marca, String motor, String cor ) {
        System.out.println("---------contruindo carro completo------------");
        this.modelo.setModelo(modelo);
        this.marca.setMarca(marca);
        this.motor.setMotor(motor);
        this.cor.setCor(cor);
        System.out.print("Carro modelo " + modelo + ", Marca " + marca + ", Motor " + motor + " e Cor " + cor + " contruido com sucesso.");
    }
}


