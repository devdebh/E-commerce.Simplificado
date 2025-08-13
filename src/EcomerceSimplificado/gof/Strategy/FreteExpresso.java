package EcomerceSimplificado.gof.Strategy;

public class FreteExpresso implements EstrategiaFrete{
    public double calcular (double pesoTotal, double distanciaKm){
        return 15.0 + (pesoTotal * 3.0) + (distanciaKm * 0.5);

    }
}
