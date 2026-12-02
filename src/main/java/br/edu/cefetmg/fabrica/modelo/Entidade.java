package br.edu.cefetmg.fabrica.modelo;

public abstract class Entidade implements Interagivel {
    protected Posicao posicao;
    protected char simbolo;
    protected boolean bloqueante;

    public Entidade(Posicao posicao, char simbolo, boolean bloqueante) {
        if (posicao == null) {
            throw new IllegalArgumentException("A posicao da entidade nao pode ser nula.");
        }
        this.posicao = posicao;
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
        if (novaPosicao == null) {
            throw new IllegalArgumentException("Nova posicao nao pode ser nula.");
        }
        this.posicao = novaPosicao;
    }
}