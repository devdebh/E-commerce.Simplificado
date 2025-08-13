import EcomerceSimplificado.gof.Facade.ProcessadorPedidos;
import EcomerceSimplificado.gof.Singleton.ConexaoBancoDados;
import EcomerceSimplificado.gof.Strategy.*;

public class Main {
    public static void main (String[] args){
        // Singleton
        ConexaoBancoDados consulta = ConexaoBancoDados.getInstancia();
        consulta.executarQuery();
        System.out.println(consulta);
        consulta = ConexaoBancoDados.getInstancia();
        consulta.executarQuery();
        System.out.println(consulta);

        // Strategy
        EstrategiaFrete freteNormal = new FreteNormal();
        EstrategiaFrete freteExpresso = new FreteExpresso();

        CalculadoraFrete calculadora = new CalculadoraFrete(freteNormal);
        double pesoPedido = 10.0;
        double distanciaKm = 15.0;
        double valorFreteNormal = calculadora.calcularFrete(pesoPedido,distanciaKm);

        System.out.println("Frete normal R$: " + valorFreteNormal);
        System.out.println("--------------------");

        calculadora.setEstrategia(freteExpresso);
        double valorFreteExpresso = calculadora.calcularFrete(pesoPedido,distanciaKm);
        System.out.println("Frete expresso R$: " + valorFreteExpresso);


        // Facade
        ProcessadorPedidos processador = new ProcessadorPedidos();
        processador.finalizarCompra(
                "1234",
                2,
                "1234.5678.9101.1123",
                "Rua dos Anjos, 333",
                "clientefantasia@gmail.com"

        );

    }
}