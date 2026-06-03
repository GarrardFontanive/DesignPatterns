package concessionaria;

public class Cliente {
    public static void main (String[] args){
        ConcessionariaDirector c =
                new ConcessionariaDirector(new FiatBuilder());
        c.contruirCarro();
        CarroProduct carro = c.getCarro();
        System.out.println(carro);

        c = new ConcessionariaDirector(new VolksBuilder());
        c.contruirCarro();
        carro = c.getCarro();
        System.out.println(carro);

    }
}
