package br.edu.solid;

public class EmailNotificacaoService implements NotificacaoService {

    @Override
    public void notificar(String destinatario, String mensagem) {
        System.out.println("Enviando e-mail para " + destinatario + ": " + mensagem);
    }
}
