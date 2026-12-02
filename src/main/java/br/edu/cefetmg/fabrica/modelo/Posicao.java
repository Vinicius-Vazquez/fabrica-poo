package br.edu.cefetmg.fabrica.modelo;

import java.util.Objects;

public class Posicao {
    private final int linha;
    private final int coluna;

    public Posicao(int linha, int coluna) {
        if (linha < 0 || coluna < 0) {
            throw new IllegalArgumentException("Coordenadas da posicao nao podem ser negativas.");
        }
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
        // TODO: retornar nova Posicao somando dLinha e dColuna
        return new Posicao(this.linha + dLinha, this.coluna + dColuna);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Posicao outra)) return false;
        return linha == outra.linha && coluna == outra.coluna;
    }

    @Override
    public int hashCode() {
        return Objects.hash(linha, coluna);
    }
}