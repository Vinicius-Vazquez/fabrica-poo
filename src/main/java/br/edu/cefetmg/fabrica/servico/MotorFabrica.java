package br.edu.cefetmg.fabrica.servico;

import br.edu.cefetmg.fabrica.modelo.CelulaEnergia;
import br.edu.cefetmg.fabrica.modelo.Entidade;
import br.edu.cefetmg.fabrica.modelo.NucleoEnergia;
import br.edu.cefetmg.fabrica.modelo.Perigo;
import br.edu.cefetmg.fabrica.modelo.Posicao;
import br.edu.cefetmg.fabrica.modelo.Robo;

import java.util.Random;

public class MotorFabrica {
    public static final int TOTAL_FASES = 10;

    private final int faseAtual;
    private final int linhas;
    private final int colunas;
    private final Entidade[][] grid;
    private final Robo robo;
    private final Posicao saida;
    private final int nucleosTotais;
    private final int custoPasso;
    private EstadoJogo estado;
    private int turno;
    private String ultimaMensagem;

    public MotorFabrica(int linhas, int colunas, int nucleosTotais) {
        if (linhas < 3 || colunas < 3) {
            throw new IllegalArgumentException("O mapa deve ter pelo menos 3x3.");
        }
        if (nucleosTotais <= 0) {
            throw new IllegalArgumentException("A quantidade de nucleos deve ser positiva.");
        }

        this.faseAtual = 1;
        this.linhas = linhas;
        this.colunas = colunas;
        this.grid = new Entidade[linhas][colunas];
        this.robo = new Robo(new Posicao(0, 0), 40, 50);
        this.saida = new Posicao(linhas - 1, colunas - 1);
        this.nucleosTotais = nucleosTotais;
        this.custoPasso = 2;
        this.estado = EstadoJogo.EM_ANDAMENTO;
        this.turno = 0;
        this.ultimaMensagem = "Colete " + nucleosTotais + " nucleo(s) e va ate a saida 'S'.";

        configurarCenarioPadrao();
    }

    public MotorFabrica(int fase) {
        if (fase < 1 || fase > TOTAL_FASES) {
            throw new IllegalArgumentException("Fase deve estar entre 1 e " + TOTAL_FASES + ".");
        }

        this.faseAtual = fase;
        int dim = dimensaoPorFase(fase);
        this.linhas = dim;
        this.colunas = dim;
        this.grid = new Entidade[linhas][colunas];

        int energiaMax = 50 + (fase - 1) * 10;
        int energiaInicial = Math.min(energiaMax, 42 + (fase - 1) * 8);
        this.robo = new Robo(new Posicao(0, 0), energiaInicial, energiaMax);
        this.saida = new Posicao(linhas - 1, colunas - 1);

        this.nucleosTotais = Math.min(6, 2 + (fase - 1) / 2);
        this.custoPasso = fase >= 7 ? 3 : 2;
        this.estado = EstadoJogo.EM_ANDAMENTO;
        this.turno = 0;
        this.ultimaMensagem = "Setor 0" + (fase < 10 ? fase : "") + fase + " ativo: colete "
                + nucleosTotais + " nucleo(s) e alcance a saida.";

        configurarFase(fase);
    }

    private static int dimensaoPorFase(int fase) {
        if (fase <= 2) return 4;
        if (fase <= 4) return 5;
        if (fase <= 6) return 6;
        if (fase <= 8) return 7;
        return 8;
    }

    private void configurarCenarioPadrao() {
        posicionar(new Posicao(0, 2), new CelulaEnergia(new Posicao(0, 2), 15));
        posicionar(new Posicao(1, 1), new Perigo(new Posicao(1, 1), 8));
        posicionar(new Posicao(1, 2), new NucleoEnergia(new Posicao(1, 2)));

        if (nucleosTotais >= 2) {
            posicionar(new Posicao(2, 1), new NucleoEnergia(new Posicao(2, 1)));
        }
        if (nucleosTotais >= 3) {
            posicionar(new Posicao(2, 2), new NucleoEnergia(new Posicao(2, 2)));
        }

        posicionar(new Posicao(1, 3), new CelulaEnergia(new Posicao(1, 3), 12));
        posicionar(new Posicao(2, 0), new Perigo(new Posicao(2, 0), 6));
    }

    private void configurarFase(int fase) {
        Random rng = new Random(fase * 7919L + linhas * 31L);
        int danoBase = 7 + fase * 2;
        int recargaBase = Math.max(12, 22 - fase);

        int colocadosNucleos = 0;
        for (int passo = 1; passo < linhas + colunas - 1 && colocadosNucleos < nucleosTotais; passo++) {
            int l = Math.min(linhas - 1, (passo * fase) % linhas);
            int c = Math.min(colunas - 1, ((linhas + colunas - 2 - passo + fase) % colunas));
            Posicao candidato = new Posicao(l, c);
            if (podeOcupar(candidato)) {
                posicionar(candidato, new NucleoEnergia(candidato));
                colocadosNucleos++;
            }
        }

        int tentativas = 0;
        while (colocadosNucleos < nucleosTotais && tentativas < linhas * colunas * 2) {
            Posicao candidato = new Posicao(rng.nextInt(linhas), rng.nextInt(colunas));
            if (podeOcupar(candidato)) {
                posicionar(candidato, new NucleoEnergia(candidato));
                colocadosNucleos++;
            }
            tentativas++;
        }

        int qtdEnergia = Math.max(2, (linhas * colunas) / 7);
        int colocadasEnergia = 0;
        tentativas = 0;
        while (colocadasEnergia < qtdEnergia && tentativas < linhas * colunas * 2) {
            Posicao candidato = new Posicao(rng.nextInt(linhas), rng.nextInt(colunas));
            if (podeOcupar(candidato)) {
                posicionar(candidato, new CelulaEnergia(candidato, recargaBase));
                colocadasEnergia++;
            }
            tentativas++;
        }

        int qtdPerigos = Math.min((linhas * colunas) / 3, 2 + fase);
        int colocadosPerigos = 0;
        tentativas = 0;
        while (colocadosPerigos < qtdPerigos && tentativas < linhas * colunas * 3) {
            Posicao candidato = new Posicao(rng.nextInt(linhas), rng.nextInt(colunas));
            // Mantem (0,1) e (1,0) livres no inicio para mobilidade inicial segura
            boolean inicialLivre = (candidato.getLinha() == 0 && candidato.getColuna() == 1)
                    || (candidato.getLinha() == 1 && candidato.getColuna() == 0);
            if (!inicialLivre && podeOcupar(candidato)) {
                posicionar(candidato, new Perigo(candidato, danoBase));
                colocadosPerigos++;
            }
            tentativas++;
        }
    }

    private boolean podeOcupar(Posicao pos) {
        return pos.dentroDosLimites(linhas, colunas)
                && !pos.equals(robo.getPosicao())
                && !pos.equals(saida)
                && grid[pos.getLinha()][pos.getColuna()] == null;
    }

    private void posicionar(Posicao pos, Entidade entidade) {
        if (pos.dentroDosLimites(linhas, colunas) && !pos.equals(robo.getPosicao()) && !pos.equals(saida)) {
            grid[pos.getLinha()][pos.getColuna()] = entidade;
        }
    }

    public boolean moverRobo(int dLinha, int dColuna) {
        if (estado != EstadoJogo.EM_ANDAMENTO) {
            ultimaMensagem = "Partida encerrada (" + estado + ").";
            return false;
        }

        Posicao destino = robo.getPosicao().deslocar(dLinha, dColuna);
        if (!destino.dentroDosLimites(linhas, colunas)) {
            ultimaMensagem = "Movimento bloqueado: fora dos limites do mapa.";
            return false;
        }

        Entidade ocupante = grid[destino.getLinha()][destino.getColuna()];
        if (ocupante != null && ocupante.isBloqueante()) {
            ultimaMensagem = "Movimento bloqueado por obstaculo.";
            return false;
        }

        turno++;
        robo.consumirEnergia(custoPasso);
        robo.moverPara(destino);

        StringBuilder log = new StringBuilder("Turno " + turno + " -> " + destino + " (-" + custoPasso + " energia).");

        if (ocupante != null) {
            ocupante.aoInteragir(robo);
            log.append(" Interagiu com '").append(ocupante.getSimbolo()).append("'.");
            grid[destino.getLinha()][destino.getColuna()] = null;
        }

        atualizarEstado(log.toString());
        return true;
    }

    private void atualizarEstado(String detalhe) {
        if (!robo.temEnergia()) {
            estado = EstadoJogo.DERROTA;
            ultimaMensagem = detalhe + " | Energia zerada! Derrota.";
            return;
        }

        if (robo.getPosicao().equals(saida)) {
            if (robo.getNucleosColetados() >= nucleosTotais) {
                estado = EstadoJogo.VITORIA;
                ultimaMensagem = detalhe + " | Setor concluido com todos os nucleos!";
            } else {
                int faltam = nucleosTotais - robo.getNucleosColetados();
                ultimaMensagem = detalhe + " | Chegou na saida, mas faltam " + faltam + " nucleo(s).";
            }
            return;
        }

        ultimaMensagem = detalhe;
    }

    public String renderizarConsole() {
        StringBuilder sb = new StringBuilder();
        for (int l = 0; l < linhas; l++) {
            for (int c = 0; c < colunas; c++) {
                Posicao atual = new Posicao(l, c);
                char simbolo = '.';

                if (atual.equals(saida)) {
                    simbolo = 'S';
                }
                if (grid[l][c] != null) {
                    simbolo = grid[l][c].getSimbolo();
                }
                if (atual.equals(robo.getPosicao())) {
                    simbolo = robo.getSimbolo();
                }

                sb.append(simbolo).append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public int getFaseAtual() {
        return faseAtual;
    }

    public int getLinhas() {
        return linhas;
    }

    public int getColunas() {
        return colunas;
    }

    public EstadoJogo getEstado() {
        return estado;
    }

    public Robo getRobo() {
        return robo;
    }

    public int getNucleosTotais() {
        return nucleosTotais;
    }

    public int getTurno() {
        return turno;
    }

    public String getUltimaMensagem() {
        return ultimaMensagem;
    }
}