package br.edu.insper.desagil.sd.pigeon;

import java.util.List;

public abstract class CaixaTemporaria extends Caixa {
    public CaixaTemporaria(String name, List<Email> emails) {
        super(name, emails);
    }

    public void limpou() {
        IO.println("limpou");
    }
}
