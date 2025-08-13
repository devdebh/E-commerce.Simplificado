package EcomerceSimplificado.gof.Strategy;

public class FreteNormal implements EstrategiaFrete {
    @Override
    public double calcular (double pesoTotal, double distanciaKm){
      /*  double pesoTotal = 0;
        double distanciaKm = 0;*/
        return  5.0 + (pesoTotal * 1.5) + (distanciaKm * 0.2);
    }
}
