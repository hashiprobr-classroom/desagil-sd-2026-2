package br.edu.insper.desagil.sd.pigeon;

import java.util.List;

public abstract class CaixaPermanente extends Caixa {
    public CaixaPermanente(String name, List<Email> emails) {
        super(name, emails);
    }

    public void arquiva(int i) {
        IO.println("arquivou " + i);
    }
}
