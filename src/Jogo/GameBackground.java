package Jogo;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;

public class GameBackground extends JFrame {
    
    public GameBackground() {
        super("O Jogo - Jogo Modelado");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centraliza a janela na tela
        setResizable(false);
        
        // Define o painel de fundo
        setContentPane(new BackgroundPanel());
        
        // Torna a janela visível
        setVisible(true);
    }
    
    // Painel interno que renderiza a imagem de fundo ou um gradiente estilizado
    private class BackgroundPanel extends JPanel {
        private Image bgImage;
        
        public BackgroundPanel() {
            setLayout(new BorderLayout());
            
            // Tenta carregar uma imagem de fundo (background.png) nos recursos
            try {
                URL imgUrl = ArtManager.class.getResource("/resources/background.png");
                if (imgUrl != null) {
                    bgImage = new ImageIcon(imgUrl).getImage();
                }
            } catch (Exception e) {
                // Silencia se não houver imagem e usa o gradiente fallback
            }
            
            // Rótulo principal de título estilizado no centro
            JLabel titleLabel = new JLabel("=== O Jogo ===", JLabel.CENTER);
            titleLabel.setFont(new Font("Monospaced", Font.BOLD, 42));
            titleLabel.setForeground(new Color(240, 240, 240));
            add(titleLabel, BorderLayout.CENTER);
            
            // Subtítulo de orientação
            JLabel subtitleLabel = new JLabel("Responda às ações nas caixas de diálogo na tela...", JLabel.CENTER);
            subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 16));
            subtitleLabel.setForeground(new Color(180, 190, 200));
            add(subtitleLabel, BorderLayout.SOUTH);
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (bgImage != null) {
                // Desenha a imagem de fundo esticada para caber no painel
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            } else {
                // Fallback: Desenha um gradiente azul escuro premium
                Graphics g2d = g;
                Color color1 = new Color(15, 23, 42);   // Slate 900
                Color color2 = new Color(30, 41, 59);   // Slate 800
                for (int y = 0; y < getHeight(); y++) {
                    float ratio = (float) y / getHeight();
                    int r = (int) (color1.getRed() * (1 - ratio) + color2.getRed() * ratio);
                    int gColor = (int) (color1.getGreen() * (1 - ratio) + color2.getGreen() * ratio);
                    int b = (int) (color1.getBlue() * (1 - ratio) + color2.getBlue() * ratio);
                    g2d.setColor(new Color(r, gColor, b));
                    g2d.drawLine(0, y, getWidth(), y);
                }
            }
        }
    }
}
