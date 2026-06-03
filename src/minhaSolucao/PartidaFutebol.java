package minhaSolucao;

public class PartidaFutebol {
    private String jogadores;
    private String arbitro;

    public PartidaFutebol() {}


    public void setJogadores(String jogadores) {
        this.jogadores = jogadores;
    }

    public void setArbitro(String arbitro) {
        this.arbitro = arbitro;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("minhaSolucao.PartidaFutebol{");
        sb.append("jogadores='").append(jogadores).append('\'');
        sb.append(", arbitro='").append(arbitro).append('\'');
        sb.append('}');
        return sb.toString();
    }
}