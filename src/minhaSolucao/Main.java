package minhaSolucao;

public class Main {
    public static void main(String[] args) {
        PartidaFutebol pf =
                Partida.criarPartidaComArbitro("Neymar", "Curvello");
        System.out.println(pf);
    }
}