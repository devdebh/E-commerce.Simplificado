package EcomerceSimplificado.gof.Strategy;

public class CalculadoraFrete {
    private EstrategiaFrete estrategia; // atributo

    public CalculadoraFrete (EstrategiaFrete estrategiaFrete){
        this.estrategia = estrategiaFrete;
    }

    public void setEstrategia (EstrategiaFrete novaEstrategia) {
        this.estrategia = novaEstrategia;
    }
    public double calcularFrete (double pesoTotal, double distanciaKm){
        return estrategia.calcular(pesoTotal,distanciaKm);
    }

}
