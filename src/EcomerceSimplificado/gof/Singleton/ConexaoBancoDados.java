package EcomerceSimplificado.gof.Singleton;

public class ConexaoBancoDados {
    private static class ConexaoBancoDadosInstancia{
        private static ConexaoBancoDados instancia = new ConexaoBancoDados();
    }
    private ConexaoBancoDados (){
        super();
    }

    public static ConexaoBancoDados getInstancia (){
        return ConexaoBancoDadosInstancia.instancia;
    }
    public void executarQuery(){
        System.out.println("Consulta realizada.");
    }
}
