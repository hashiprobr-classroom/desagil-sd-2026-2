package br.edu.insper.desagil.sd.pigeon;

import java.util.List;

public class Saida extends CaixaPermanente {
    public Saida(List<Email> emails) {
        super("Saída", emails);
    }

    @Override
    public void arquiva(int i) {
        IO.println("enviou " + i);
    }
}
