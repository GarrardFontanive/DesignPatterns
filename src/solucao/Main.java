package solucao;

public class Main {
    public static void main(String[] args) {
        Conexao conexao = new Conexao()
                .host("localhost")
                .porta(5432)
                .user("admin")
                .pass("1234");

        System.out.println(conexao);
    }
}
