package br.edu.cefetmg.fabrica.app;

import br.edu.cefetmg.fabrica.modelo.Posicao;
import br.edu.cefetmg.fabrica.servico.EstadoJogo;
import br.edu.cefetmg.fabrica.servico.MotorFabrica;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class JanelaFabrica extends JFrame {
    private static final Color BG_SPACE = new Color(7, 11, 20);
    private static final Color BG_HUD = new Color(14, 22, 38);
    private static final Color TILE_A = new Color(16, 25, 44);
    private static final Color TILE_B = new Color(12, 19, 34);
    private static final Color GRID_NEON = new Color(34, 211, 238, 55);

    private static final Color NEON_CYAN = new Color(34, 211, 238);
    private static final Color NEON_GOLD = new Color(250, 204, 21);
    private static final Color NEON_GREEN = new Color(74, 222, 128);
    private static final Color NEON_RED = new Color(251, 113, 133);
    private static final Color NEON_PURPLE = new Color(192, 132, 252);

    private int faseAtual;
    private MotorFabrica motor;

    private final PainelHolo painelHolo;
    private final JProgressBar barraEnergia;
    private final JLabel lblFase;
    private final JLabel lblNucleos;
    private final JLabel lblTurno;
    private final JLabel lblStatus;
    private final JButton btnProximaFase;

    public JanelaFabrica(int faseInicial) {
        super("AETHER-CORE // RESGATE ROBÓTICO");
        this.faseAtual = Math.max(1, Math.min(MotorFabrica.TOTAL_FASES, faseInicial));
        this.motor = new MotorFabrica(this.faseAtual);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 8));
        getContentPane().setBackground(BG_SPACE);

        this.barraEnergia = new JProgressBar(0, motor.getRobo().getEnergiaMaxima());
        this.lblFase = new JLabel();
        this.lblNucleos = new JLabel();
        this.lblTurno = new JLabel();
        this.lblStatus = new JLabel();
        this.btnProximaFase = new JButton("Próxima Fase ▸");
        this.painelHolo = new PainelHolo();

        add(criarCabecalhoFuturista(), BorderLayout.NORTH);
        add(painelHolo, BorderLayout.CENTER);
        add(criarPainelInferior(), BorderLayout.SOUTH);

        configurarTeclado();
        atualizarInterface();

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setFocusable(true);
    }

    private void configurarTeclado() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_W, KeyEvent.VK_UP -> mover(-1, 0);
                    case KeyEvent.VK_S, KeyEvent.VK_DOWN -> mover(1, 0);
                    case KeyEvent.VK_A, KeyEvent.VK_LEFT -> mover(0, -1);
                    case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> mover(0, 1);
                    case KeyEvent.VK_R -> reiniciarFase();
                    case KeyEvent.VK_N, KeyEvent.VK_ENTER -> avancarFaseSePossivel();
                    default -> { }
                }
            }
        });
    }

    private JPanel criarCabecalhoFuturista() {
        JPanel topo = new JPanel(new BorderLayout(10, 8));
        topo.setBackground(BG_HUD);
        topo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, NEON_CYAN),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));

        JPanel linhaSuperior = new JPanel(new BorderLayout());
        linhaSuperior.setOpaque(false);

        JLabel marca = new JLabel("◈ AETHER-CORE  //  UNIDADE DE RESGATE");
        marca.setForeground(NEON_CYAN);
        marca.setFont(new Font("Monospaced", Font.BOLD, 15));

        lblFase.setForeground(NEON_PURPLE);
        lblFase.setFont(new Font("Monospaced", Font.BOLD, 13));

        lblTurno.setForeground(new Color(148, 163, 184));
        lblTurno.setFont(new Font("Monospaced", Font.BOLD, 12));

        JPanel direita = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 0));
        direita.setOpaque(false);
        direita.add(lblFase);
        direita.add(lblTurno);

        linhaSuperior.add(marca, BorderLayout.WEST);
        linhaSuperior.add(direita, BorderLayout.EAST);

        JPanel telemetria = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 4));
        telemetria.setOpaque(false);

        JLabel lblCap = new JLabel("CÉLULA:");
        lblCap.setForeground(new Color(148, 163, 184));
        lblCap.setFont(new Font("Monospaced", Font.BOLD, 11));

        barraEnergia.setPreferredSize(new Dimension(180, 16));
        barraEnergia.setStringPainted(true);
        barraEnergia.setBackground(TILE_B);
        barraEnergia.setForeground(NEON_GREEN);

        lblNucleos.setForeground(NEON_GOLD);
        lblNucleos.setFont(new Font("Monospaced", Font.BOLD, 12));

        telemetria.add(lblCap);
        telemetria.add(barraEnergia);
        telemetria.add(lblNucleos);

        topo.add(linhaSuperior, BorderLayout.NORTH);
        topo.add(telemetria, BorderLayout.SOUTH);
        return topo;
    }

    private JPanel criarPainelInferior() {
        JPanel inferior = new JPanel(new BorderLayout(8, 8));
        inferior.setBackground(BG_HUD);
        inferior.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(56, 189, 248, 90)),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));

        lblStatus.setForeground(new Color(226, 232, 240));
        lblStatus.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JPanel barraAcoes = new JPanel(new BorderLayout(10, 0));
        barraAcoes.setOpaque(false);

        JLabel legenda = new JLabel("[WASD/Setas] Mover   [R] Reiniciar   ◆ Núcleo   + Carga   ▲ Perigo   ◎ Portal");
        legenda.setForeground(new Color(148, 163, 184));
        legenda.setFont(new Font("Monospaced", Font.PLAIN, 11));

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        botoes.setOpaque(false);

        JButton btnReiniciar = new JButton("Reiniciar (R)");
        btnReiniciar.setFocusable(false);
        btnReiniciar.addActionListener(e -> reiniciarFase());

        btnProximaFase.setFocusable(false);
        btnProximaFase.addActionListener(e -> {
            if (faseAtual < MotorFabrica.TOTAL_FASES) {
                carregarFase(faseAtual + 1);
            } else {
                carregarFase(1);
            }
        });

        botoes.add(btnReiniciar);
        botoes.add(btnProximaFase);

        barraAcoes.add(legenda, BorderLayout.WEST);
        barraAcoes.add(botoes, BorderLayout.EAST);

        inferior.add(lblStatus, BorderLayout.NORTH);
        inferior.add(barraAcoes, BorderLayout.SOUTH);
        return inferior;
    }

    private void mover(int dLinha, int dColuna) {
        if (motor.getEstado() == EstadoJogo.EM_ANDAMENTO) {
            motor.moverRobo(dLinha, dColuna);
            atualizarInterface();
            painelHolo.repaint();
            requestFocusInWindow();
        }
    }

    private void reiniciarFase() {
        carregarFase(faseAtual);
    }

    private void avancarFaseSePossivel() {
        if (motor.getEstado() == EstadoJogo.VITORIA && faseAtual < MotorFabrica.TOTAL_FASES) {
            carregarFase(faseAtual + 1);
        }
    }

    private void carregarFase(int novaFase) {
        this.faseAtual = Math.max(1, Math.min(MotorFabrica.TOTAL_FASES, novaFase));
        this.motor = new MotorFabrica(this.faseAtual);
        barraEnergia.setMaximum(motor.getRobo().getEnergiaMaxima());
        painelHolo.atualizarTamanho();
        pack();
        setLocationRelativeTo(null);
        atualizarInterface();
        painelHolo.repaint();
        requestFocusInWindow();
    }

    private void atualizarInterface() {
        int energia = motor.getRobo().getEnergia();
        int max = motor.getRobo().getEnergiaMaxima();
        int coletados = motor.getRobo().getNucleosColetados();
        int total = motor.getNucleosTotais();

        lblFase.setText(String.format("FASE %02d/%02d (%dx%d)",
                faseAtual, MotorFabrica.TOTAL_FASES, motor.getLinhas(), motor.getColunas()));
        lblTurno.setText(String.format("CICLO %02d", motor.getTurno()));
        lblNucleos.setText("NÚCLEOS: " + coletados + "/" + total);

        barraEnergia.setValue(energia);
        barraEnergia.setString(energia + " / " + max);
        if (energia > max * 0.5) {
            barraEnergia.setForeground(NEON_GREEN);
        } else if (energia > max * 0.25) {
            barraEnergia.setForeground(NEON_GOLD);
        } else {
            barraEnergia.setForeground(NEON_RED);
        }

        if (motor.getEstado() == EstadoJogo.VITORIA) {
            if (faseAtual < MotorFabrica.TOTAL_FASES) {
                lblStatus.setForeground(NEON_GREEN);
                lblStatus.setText("SETOR CONCLUÍDO! Pressione ENTER ou 'Próxima Fase ▸' para o Setor " + (faseAtual + 1) + ".");
                btnProximaFase.setText("Próxima Fase ▸");
                btnProximaFase.setEnabled(true);
            } else {
                lblStatus.setForeground(NEON_GOLD);
                lblStatus.setText("TODOS OS 10 SETORES CONCLUÍDOS! Missão completa.");
                btnProximaFase.setText("Jogar Novamente");
                btnProximaFase.setEnabled(true);
            }
        } else if (motor.getEstado() == EstadoJogo.DERROTA) {
            lblStatus.setForeground(NEON_RED);
            lblStatus.setText("FALHA DE ENERGIA! Pressione R para reiniciar a fase.");
            btnProximaFase.setText("Próxima Fase ▸");
            btnProximaFase.setEnabled(false);
        } else {
            lblStatus.setForeground(new Color(226, 232, 240));
            lblStatus.setText(motor.getUltimaMensagem());
            btnProximaFase.setText("Próxima Fase ▸");
            btnProximaFase.setEnabled(false);
        }
    }

    private class PainelHolo extends JPanel {
        PainelHolo() {
            setBackground(BG_SPACE);
            atualizarTamanho();
        }

        void atualizarTamanho() {
            int tam = tamanhoCelula();
            setPreferredSize(new Dimension(motor.getColunas() * tam, motor.getLinhas() * tam));
        }

        private int tamanhoCelula() {
            int maiorDim = Math.max(motor.getLinhas(), motor.getColunas());
            if (maiorDim <= 4) return 96;
            if (maiorDim <= 6) return 80;
            return 68;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int tam = tamanhoCelula();
            int linhas = motor.getLinhas();
            int colunas = motor.getColunas();
            String[] linhasMapa = motor.renderizarConsole().split("\n");

            for (int l = 0; l < linhas; l++) {
                String[] tokens = linhasMapa[l].trim().split("\\s+");
                for (int c = 0; c < colunas; c++) {
                    int x = c * tam;
                    int y = l * tam;

                    g2.setColor((l + c) % 2 == 0 ? TILE_A : TILE_B);
                    g2.fillRect(x, y, tam, tam);

                    g2.setColor(GRID_NEON);
                    g2.drawRect(x, y, tam, tam);

                    if (l == linhas - 1 && c == colunas - 1) {
                        desenharPortalSaida(g2, x, y, tam);
                    }

                    char simbolo = tokens.length > c ? tokens[c].charAt(0) : '.';
                    switch (simbolo) {
                        case 'N' -> desenharNucleoPlasma(g2, x, y, tam);
                        case 'E' -> desenharCelulaCarga(g2, x, y, tam);
                        case 'P' -> desenharPerigoLaser(g2, x, y, tam);
                        default -> { }
                    }
                }
            }

            Posicao posRobo = motor.getRobo().getPosicao();
            desenharDroneResgate(g2, posRobo.getColuna() * tam, posRobo.getLinha() * tam, tam);

            g2.dispose();
        }

        private void desenharPortalSaida(Graphics2D g2, int x, int y, int tam) {
            int pad = Math.max(8, tam / 8);
            g2.setColor(new Color(192, 132, 252, 40));
            g2.fillRoundRect(x + pad, y + pad, tam - pad * 2, tam - pad * 2, 18, 18);
            g2.setColor(NEON_PURPLE);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawRoundRect(x + pad, y + pad, tam - pad * 2, tam - pad * 2, 18, 18);
            g2.setFont(new Font("Monospaced", Font.BOLD, Math.max(10, tam / 8)));
            g2.drawString("PORTAL", x + pad + 6, y + tam - pad - 6);
        }

        private void desenharNucleoPlasma(Graphics2D g2, int x, int y, int tam) {
            int cx = x + tam / 2;
            int cy = y + tam / 2;
            int r = tam / 4;

            g2.setColor(new Color(250, 204, 21, 50));
            g2.fillOval(cx - r - 6, cy - r - 6, (r + 6) * 2, (r + 6) * 2);

            int[] px = {cx, cx + r, cx, cx - r};
            int[] py = {cy - r, cy, cy + r, cy};
            g2.setColor(NEON_GOLD);
            g2.fillPolygon(px, py, 4);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawPolygon(px, py, 4);
        }

        private void desenharCelulaCarga(Graphics2D g2, int x, int y, int tam) {
            int pad = tam / 4;
            int w = tam - pad * 2;
            g2.setColor(new Color(74, 222, 128, 45));
            g2.fillRoundRect(x + pad - 3, y + pad - 3, w + 6, w + 6, 14, 14);
            g2.setColor(NEON_GREEN);
            g2.fillRoundRect(x + pad, y + pad, w, w, 10, 10);
            g2.setColor(BG_SPACE);
            g2.setFont(new Font("Monospaced", Font.BOLD, Math.max(14, tam / 4)));
            g2.drawString("+", x + tam / 2 - 5, y + tam / 2 + 5);
        }

        private void desenharPerigoLaser(Graphics2D g2, int x, int y, int tam) {
            int cx = x + tam / 2;
            int pad = tam / 5;
            int[] px = {cx, x + tam - pad, x + pad};
            int[] py = {y + pad, y + tam - pad, y + tam - pad};

            g2.setColor(new Color(251, 113, 133, 45));
            g2.fillPolygon(px, py, 3);
            g2.setColor(NEON_RED);
            g2.fillPolygon(px, py, 3);
            g2.setColor(BG_SPACE);
            g2.setFont(new Font("Monospaced", Font.BOLD, Math.max(14, tam / 4)));
            g2.drawString("!", cx - 4, y + tam - pad - 6);
        }

        private void desenharDroneResgate(Graphics2D g2, int x, int y, int tam) {
            int cx = x + tam / 2;
            int pad = tam / 5;
            int corpoW = tam - pad * 2;
            int corpoH = tam - pad * 2;

            // Halo ciano
            g2.setColor(new Color(34, 211, 238, 55));
            g2.fillOval(x + pad - 6, y + pad - 6, corpoW + 12, corpoH + 12);

            // Antena
            g2.setColor(NEON_CYAN);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawLine(cx, y + 6, cx, y + pad);
            g2.fillOval(cx - 4, y + 3, 8, 8);

            // Corpo gradiente
            g2.setPaint(new GradientPaint(x + pad, y + pad, NEON_CYAN, x + pad, y + pad + corpoH, new Color(2, 132, 199)));
            g2.fillRoundRect(x + pad, y + pad, corpoW, corpoH, 16, 16);

            // Viseira escura
            int visW = Math.max(16, corpoW - 14);
            int visH = Math.max(10, corpoH / 3);
            int visX = cx - visW / 2;
            int visY = y + pad + corpoH / 4;
            g2.setColor(BG_SPACE);
            g2.fillRoundRect(visX, visY, visW, visH, 8, 8);

            // Olhos brilhantes
            g2.setColor(NEON_GOLD);
            g2.fillOval(visX + 4, visY + visH / 2 - 3, 6, 6);
            g2.fillOval(visX + visW - 10, visY + visH / 2 - 3, 6, 6);
        }
    }
}