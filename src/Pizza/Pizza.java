package Pizza;

public class Pizza {
    private int tamanho;
    private String sabor;
    private String adicionais;
    private double preco;

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public String getAdicionais() {
        return adicionais;
    }

    public void setAdicionais(String adicionais) {
        this.adicionais = adicionais;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Pizza{");
        sb.append("tamanho=").append(tamanho);
        sb.append(", sabor='").append(sabor).append('\'');
        sb.append(", adicionais='").append(adicionais).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
