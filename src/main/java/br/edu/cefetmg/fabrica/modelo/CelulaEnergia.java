package br.edu.cefetmg.fabrica.modelo;

public class CelulaEnergia extends Entidade {
    private final int valorRecarga;

    public CelulaEnergia(Posicao posicao, int valorRecarga) {
        super(posicao, 'E', false);
        if (valorRecarga <= 0) {
            throw new IllegalArgumentException("Valor de recarga deve ser positivo.");
        }
        this.valorRecarga = valorRecarga;
    }

    public int getValorRecarga() {
        return valorRecarga;
    }

    @Override
    public void aoInteragir(Robo robo) {
        if (robo == null) {
            throw new IllegalArgumentException("Robo nao pode ser nulo.");
        }
        robo.recarregar(valorRecarga);
    }
}