package negocio;

public class QueijoDuplo extends AdicionalDecorator{

    public QueijoDuplo(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", Queijo Duplo";
    }

    @Override
    public double getCusto() {
        return super.getCusto() + 5.00; 
    }
    
}

//Decoradores Concretos (Concrete Decorators)
//São os ingredientes adicionais (como "queijo duplo", "borda recheada", "bacon", etc.). Eles estendem o AdicionalDecorator e adicionam suas responsabilidades.
