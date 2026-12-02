package br.edu.cefetmg.fabrica.modelo;

import java.util.Objects;

public class Posicao {
    private final int linha;
    private final int coluna;

    public Posicao(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
    }

    public int getLinha() {
        return linha;
    }

    public int getColuna() {
        return coluna;
    }

    public Posicao deslocar(int dLinha, int dColuna) {
        return new Posicao(this.linha + dLinha, this.coluna + dColuna);
    }

    public boolean dentroDosLimites(int linhas, int colunas) {
        return linha >= 0 && linha < linhas && coluna >= 0 && coluna < colunas;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Posicao outra)) return false;
        return linha == outra.linha && coluna == outra.coluna;
    }

    @Override
    public int hashCode() {
        return Objects.hash(linha, coluna);
    }

    @Override
    public String toString() {
        return "(" + linha + ", " + coluna + ")";
    }
}