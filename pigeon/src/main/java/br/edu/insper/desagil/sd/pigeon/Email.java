package br.edu.insper.desagil.sd.pigeon;

public class Email {
    private String remetente;
    private String destinatario;
    private String assunto;
    private String conteudo;

    public Email() {
        this.remetente = null;
        this.destinatario = null;
        this.assunto = null;
        this.conteudo = null;
    }

    public String getRemetente() {
        return remetente;
    }

    public void setRemetente(String remetente) {
        this.remetente = remetente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }
}
