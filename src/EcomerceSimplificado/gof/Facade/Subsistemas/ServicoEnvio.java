package EcomerceSimplificado.gof.Facade.Subsistemas;

public class ServicoEnvio {
    public void agendarEnvio (String endereco, String idProduto){
        System.out.println("Agendando o envio do produto de ID " + idProduto + " para o endereço " + endereco + ".");
    }
}
