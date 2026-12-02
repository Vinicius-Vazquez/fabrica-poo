package br.edu.cefetmg.fabrica.app;

import javax.swing.SwingUtilities;

public class MainGrafico {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JanelaFabrica janela = new JanelaFabrica(1);
            janela.setVisible(true);
            janela.requestFocusInWindow();
        });
    }
}