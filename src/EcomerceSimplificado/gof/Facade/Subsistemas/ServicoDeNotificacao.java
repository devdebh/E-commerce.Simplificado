package EcomerceSimplificado.gof.Facade.Subsistemas;

public class ServicoDeNotificacao {
    public void enviarEmail (String email, String mensagem) {
        System.out.println("Enviando e-mail para " + email + ": " + mensagem);
    }
}
