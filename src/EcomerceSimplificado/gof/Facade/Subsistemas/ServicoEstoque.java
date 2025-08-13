package EcomerceSimplificado.gof.Facade.Subsistemas;

public class ServicoEstoque {
    public boolean removerProduto (String idProduto, int quantidade){
        System.out.println("Removendo " + quantidade + " unidades do produto com ID " + idProduto);
        return true;
    }
}
