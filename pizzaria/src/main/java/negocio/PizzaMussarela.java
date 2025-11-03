package negocio;

public class PizzaMussarela implements Pizza{

    @Override
    public String getDescricao() {
        return "Pizza de Mussarela (Base)";
    }

    @Override
    public double getCusto() {
        return 59.99;
    }
    
}
