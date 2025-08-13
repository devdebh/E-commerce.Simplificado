package EcomerceSimplificado.gof.Facade.Subsistemas;

public class ServicoPagamento {

    public boolean processarPagamento( double valor, String cartão) {
        System.out.println("Processando o pagamento no valor de R$" + valor + ", pago através do cartão " + cartão + ".");
        return true;
    }
}
