package negocio;

public interface Pizza {
    String getDescricao();
    double getCusto();
}

//Define a interface comum tanto para as pizzas base (componentes concretos) quanto para os ingredientes extras (decoradores).