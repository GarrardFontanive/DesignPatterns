package SolucaoProfessor;

public class Comunica {
    private static Comunica com;

    private int codigo;
    private String msg;
    private boolean tipo;

    private Comunica() {}

    public static Comunica getInstance() {
        if (com == null)
            com = new Comunica();
        return  com;
    }

    public static Comunica getCom() {
        return com;
    }

    public static void setCom(Comunica com) {
        Comunica.com = com;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public boolean isTipo() {
        return tipo;
    }

    public void setTipo(boolean tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Comunica{");
        sb.append("codigo=").append(codigo);
        sb.append(", msg='").append(msg).append('\'');
        sb.append(", tipo=").append(tipo);
        sb.append('}');
        return sb.toString();
    }
}
