package br.edu.insper.desagil.sd.pigeon;

import java.util.ArrayList;
import java.util.List;

public abstract class Caixa {
    private String nome;
    private List<Email> emails;

    public Caixa(String nome, List<Email> emails) {
        this.nome = nome;
        this.emails = emails;
    }

    public String getNome() {
        return nome;
    }

    public List<Email> getEmails() {
        return emails;
    }

    public List<Email> copiaTodos() {
        List<Email> copia = new ArrayList<>();
        for (Email email : emails) {
            copia.add(copiaUm(email));
        }
        return copia;
    }

    private Email copiaUm(Email email) {
        Email copia = new Email();
        copia.setRemetente(email.getRemetente());
        copia.setDestinatario(email.getDestinatario());
        copia.setAssunto(email.getAssunto());
        copia.setConteudo(email.getConteudo());
        return copia;
    }
}
