package br.edu.cefetmg.fabrica.servico;

import br.edu.cefetmg.fabrica.modelo.Entidade;
import br.edu.cefetmg.fabrica.modelo.Posicao;
import br.edu.cefetmg.fabrica.modelo.Robo;

public class MotorFabrica {
    private final int linhas;
    private final int colunas;
    private final Entidade[][] grid;
    private final Robo robo;
    private final Posicao saida;
    private final int nucleosTotais;
    private EstadoJogo estado;

    public MotorFabrica(int linhas, int colunas, int nucleosTotais) {
        if (linhas < 4 || colunas < 4 || nucleosTotais <= 0) {
            throw new IllegalArgumentException("Parametros iniciais do mapa invalidos.");
        }
        this.linhas = linhas;
        this.colunas = colunas;
        this.nucleosTotais = nucleosTotais;
        this.grid = new Entidade[linhas][colunas];
        this.robo = new Robo(new Posicao(0, 0), 100);
        this.saida = new Posicao(linhas - 1, colunas - 1);
        this.estado = EstadoJogo.EM_ANDAMENTO;
        // TODO: posicionar nucleos, celulas de energia e perigos no grid
    }

    public void moverRobo(int dLinha, int dColuna) {
        // TODO: validar estado EM_ANDAMENTO, limites do grid, custo por passo,
        // chamada a aoInteragir(...) e atualizacao de VITORIA / DERROTA
    }

    public EstadoJogo getEstado() {
        return estado;
    }

    public Robo getRobo() {
        return robo;
    }

    public String renderizarConsole() {
        // TODO: montar representacao visual simples do grid com 'R', 'S' (saida), entidades e '.'
        return "";
    }
}