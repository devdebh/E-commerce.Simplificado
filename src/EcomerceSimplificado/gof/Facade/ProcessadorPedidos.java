package EcomerceSimplificado.gof.Facade;

import EcomerceSimplificado.gof.Facade.Subsistemas.ServicoDeNotificacao;
import EcomerceSimplificado.gof.Facade.Subsistemas.ServicoEnvio;
import EcomerceSimplificado.gof.Facade.Subsistemas.ServicoEstoque;
import EcomerceSimplificado.gof.Facade.Subsistemas.ServicoPagamento;

public class ProcessadorPedidos {
    private ServicoPagamento servicoPagamento;
    private ServicoEstoque servicoEstoque;
    private ServicoEnvio servicoEnvio;
    private ServicoDeNotificacao servicoDeNotificacao;

    public ProcessadorPedidos(){
        this.servicoPagamento = new ServicoPagamento();
        this.servicoEstoque = new ServicoEstoque();
        this.servicoEnvio = new ServicoEnvio();
        this.servicoDeNotificacao = new ServicoDeNotificacao();
    }

    public void finalizarCompra(String produtoId, int quantidade, String cartao, String endereco, String email) {
        System.out.println("Iniciando a finalização da compra...");
        boolean pagamentoOk = servicoPagamento.processarPagamento(100.0 * quantidade, cartao);
        if (pagamentoOk) {
            servicoEnvio.agendarEnvio(endereco, produtoId);
            String mensagem = "Seu pedido de quantidade " + quantidade + " foi processado e será enviado.";
            servicoDeNotificacao.enviarEmail(email, mensagem);
        } else {
            System.out.println("Falha ao processar compra.");
        }
    }
}
