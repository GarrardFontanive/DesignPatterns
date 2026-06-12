package Aula1206.proxy;

public class main {
    Servico proxyAdmin = new ProxyControleAcesso("admin");
   // proxyAdmin.executar();

    Servico proxyUsuarioComum = new ProxyControleAcesso("comum");
   // proxyAdmin.executar();
}
