package negocio;

public abstract class AdicionalDecorator implements Pizza{
    
    //Referencia para pizza que sera decorada
    protected Pizza pizzaDecorada;

    //construtor para receber o objeto a ser decorado
    public AdicionalDecorator(Pizza pizza){
        this.pizzaDecorada = pizza;
    }

    // Delega os métodos para a pizza decorada (comportamento padrão)
    @Override
    public String getDescricao() {
        return pizzaDecorada.getDescricao();
    }

    @Override
    public double getCusto() {
        return pizzaDecorada.getCusto();
    }
}

//É a classe abstrata que implementa a interface Pizza e contém uma referência à Pizza que está sendo decorada (composição).