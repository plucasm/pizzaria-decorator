package negocio;

public class BordaRecheada extends AdicionalDecorator{

    public BordaRecheada(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", Borda Recheada";
    }

    @Override
    public double getCusto() {
        return super.getCusto() + 10.00; 
    }
    
}
