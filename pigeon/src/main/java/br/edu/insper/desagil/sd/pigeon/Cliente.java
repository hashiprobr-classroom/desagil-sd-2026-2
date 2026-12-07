package br.edu.insper.desagil.sd.pigeon;

import java.util.HashMap;
import java.util.Map;

public class Cliente {
    private Email rascunho;
    private Map<String, Caixa> caixas;

    public Cliente() {
        this.rascunho = null;
        this.caixas = new HashMap<>();
    }

    public Email getRascunho() {
        return rascunho;
    }

    public void setRascunho(Email rascunho) {
        this.rascunho = rascunho;
    }

    public void adiciona(String rotulo, Caixa caixa) {
        caixas.put(rotulo, caixa);
    }

    public Caixa obtem(String rotulo) {
        return caixas.get(rotulo);
    }
}
