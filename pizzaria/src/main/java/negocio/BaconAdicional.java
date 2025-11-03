package negocio;

public class BaconAdicional extends AdicionalDecorator{

    public BaconAdicional(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", Bacon adicional";
    }

    @Override
    public double getCusto() {
        return super.getCusto() + 5.00; 
    }
}
