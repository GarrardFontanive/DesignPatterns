package minhaSolucao;

public class Partida {

    public static PartidaFutebol criarPartidaComArbitro(String jogadores, String nomeArbitro) {
        PartidaFutebol pf = new PartidaFutebol();
        pf.setJogadores(jogadores);
        pf.setArbitro(nomeArbitro);
        return pf;
    }
}