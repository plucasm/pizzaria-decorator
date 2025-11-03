package apresentacao;

import negocio.PizzaMussarela;
import negocio.QueijoDuplo;
import negocio.BaconAdicional;
import negocio.BordaRecheada;
import negocio.Pizza;
import negocio.PizzaCalabresa;

public class Pizzaria {
    public static void main(String[] args) {
        
        //Pizza base
        Pizza mussarela = new PizzaMussarela();

        //Adicional
        mussarela = new BaconAdicional(mussarela);
        mussarela = new BordaRecheada(mussarela);
        System.out.println("\n\t-------------------------------------------\n");
        System.out.println(String.format("PEDIDO 1 \n%s \nCusto: R$%.2f", mussarela.getDescricao(), mussarela.getCusto()));

        System.out.println("\n\t-------------------------------------------\n");

        Pizza calabresa = new PizzaCalabresa();
        calabresa = new QueijoDuplo(calabresa);
        System.out.println(String.format("PEDIDO 2 \n%s \nCusto: R$%.2f", calabresa.getDescricao(), calabresa.getCusto()));

        System.out.println("\n\t-------------------------------------------\n");
        
    }
}
