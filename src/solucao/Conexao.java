package solucao;

public class Conexao {
    private String host;
    private int porta;
    private String user;
    private String pass;

    public Conexao host(String host) {
        this.host = host;
        return this;
    }

    public Conexao porta(int porta) {
        this.porta = porta;
        return this;
    }

    public Conexao user(String user) {
        this.user = user;
        return this;
    }

    public Conexao pass(String pass) {
        this.pass = pass;
        return this;
    }

    public String getHost() {
        return host;
    }

    public int getPorta() {
        return porta;
    }

    public String getUser() {
        return user;
    }

    public String getPass() {
        return pass;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Conexao{");
        sb.append("host='").append(host).append('\'');
        sb.append(", porta=").append(porta);
        sb.append(", user='").append(user).append('\'');
        sb.append(", pass='").append(pass).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
