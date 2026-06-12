package Aula1206.proxy;

public class ServicoReal implements Servico{
    @Override
    public void executar() {
        System.out.println("Executar servico reak");
    }
}
