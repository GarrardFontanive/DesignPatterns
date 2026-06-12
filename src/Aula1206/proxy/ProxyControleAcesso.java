package Aula1206.proxy;

public class ProxyControleAcesso implements Servico{
    private ServicoReal servicoReal;
    private String usuario;

    public ProxyControleAcesso (String usuario) {
        this.usuario = usuario;
    }

    @Override
    public void executar() {
        if (this.verificarPermissao()) {
            if (this.servicoReal == null) {
                this.servicoReal = new ServicoReal();
            }
            this.servicoReal.executar();
        } else {
            System.out.println("Usuario " + usuario + "nao tem permissao para entrada");
        }
    }

    public boolean verificarPermissao() {
        return this.usuario.equals("admin");
    }
}
