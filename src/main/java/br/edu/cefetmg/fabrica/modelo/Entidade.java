package br.edu.cefetmg.fabrica.modelo;

import java.util.Objects;

public abstract class Entidade implements Interagivel {
    protected Posicao posicao;
    protected final char simbolo;
    protected final boolean bloqueante;

    protected Entidade(Posicao posicao, char simbolo, boolean bloqueante) {
        this.posicao = Objects.requireNonNull(posicao, "Posicao nao pode ser nula.");
        this.simbolo = simbolo;
        this.bloqueante = bloqueante;
    }

    public Posicao getPosicao() {
        return posicao;
    }

    public char getSimbolo() {
        return simbolo;
    }

    public boolean isBloqueante() {
        return bloqueante;
    }

    public void moverPara(Posicao novaPosicao) {
        this.posicao = Objects.requireNonNull(novaPosicao, "Nova posicao nao pode ser nula.");
    }
}