package negocio;

public class PizzaCalabresa implements Pizza{

    @Override
    public String getDescricao() {
        return "Pizza de Calabresa (Base)";
    }

    @Override
    public double getCusto() {
        return 55.99;
    }
    
}

//Componente Concreto (Concrete Component)
//São as pizzas base que serão decoradas. Elas implementam a interface Pizza.
