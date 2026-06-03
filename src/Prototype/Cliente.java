package Prototype;

public class Cliente {
    public static void main(String[] args){
        PalioPrototype prototipoPalio = new PalioPrototype();
        CarroPrototype PalioNovo = prototipoPalio.clonar();
        PalioNovo.setValorCompra(27000);

        PalioPrototype palioUsado = (PalioPrototype) prototipoPalio.clonar();
        palioUsado.setValorCompra(21000);

    }
}

//pesquisar singleton, factory method, builder, fluente interface, abstract factory e prototype
//apresentar dois codigos fonte de solução