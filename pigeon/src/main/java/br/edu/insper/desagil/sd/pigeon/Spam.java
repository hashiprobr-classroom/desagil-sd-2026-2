package br.edu.insper.desagil.sd.pigeon;

import java.util.List;

public class Spam extends CaixaTemporaria {
    public Spam(List<Email> emails) {
        super("Spam", emails);
    }

    public void limpou() {
        IO.println("treinou");
    }
}
