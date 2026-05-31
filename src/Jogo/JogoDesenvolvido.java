package Jogo;

import Armas.*;
import Personagens.*;
import excecoes.AcaoInvalidaException;

public class JogoDesenvolvido {
    public static void main(String[] args) {
        // Inicializa a janela de fundo (JFrame) do jogo
        new GameBackground();

        // Criando as instâncias dos personagens equipados com suas armas padrão
        Personagem soldado = new Soldado(10, "Soldado Recruta", new Revolver());
        Personagem general = new General(5, "General Blindado", new Fuzil());
        Personagem sumo = new lutSUMO(3, "Lutador de Sumô", new Desarmado());
        Personagem mago = new Mago(15, "Mago Merlin", new Magia());
        Personagem dragao = new DragaoAlado(35, "Dragão Branco de Olhos Azuis", new BaforadaFogo());

        Personagem[] listaPersonagens = { soldado, general, sumo, mago, dragao };

        boolean jogando = true;
        while (jogando) {
            // Exibir menu para seleção de personagem
            StringBuilder menu = new StringBuilder("Escolha um Personagem para controlar:\n");
            for (int i = 0; i < listaPersonagens.length; i++) {
                menu.append((i + 1)).append(" - ").append(listaPersonagens[i].getNome())
                    .append(" (Arma: ").append(listaPersonagens[i].getArma().getClass().getSimpleName()).append(")\n");
            }
            menu.append("0 - Sair do Jogo");

            int escolha = InOut.leInt(menu.toString());

            if (escolha == 0) {
                jogando = false;
                InOut.MsgDeInformacao("Jogo", "Obrigado por jogar JogoDesenvolvido! Até a próxima.");
                continue;
            }

            if (escolha < 1 || escolha > listaPersonagens.length) {
                InOut.MsgDeErro("Opção Inválida", "Escolha um personagem de 1 a " + listaPersonagens.length);
                continue;
            }

            Personagem p = listaPersonagens[escolha - 1];
            boolean acoes = true;

            while (acoes) {
                String acaoMenu = "Ações para " + p.getNome() + ":\n" +
                        "1 - Desenhar\n" +
                        "2 - Falar\n" +
                        "3 - Usar Arma (Atacar)\n" +
                        "4 - Correr\n" +
                        "5 - Voar\n" +
                        "6 - Mudar Arma\n" +
                        "0 - Voltar ao Menu Principal";

                int acao = InOut.leInt(acaoMenu);

                try {
                    switch (acao) {
                        case 1:
                            p.desenhar();
                            break;
                        case 2:
                            String fala = InOut.leString("O que " + p.getNome() + " deve dizer?");
                            if (fala != null && !fala.trim().isEmpty()) {
                                p.falar(fala);
                            }
                            break;
                        case 3:
                            p.arma();
                            break;
                        case 4:
                            p.correr();
                            break;
                        case 5:
                            p.voar();
                            break;
                        case 6:
                            String menuArmas = "Escolha uma nova arma:\n" +
                                    "1 - Revólver\n" +
                                    "2 - Fuzil\n" +
                                    "3 - Desarmado (Punhos)\n" +
                                    "4 - Faca\n" +
                                    "5 - Magia\n" +
                                    "6 - Baforada de Fogo";
                            int escolhaArma = InOut.leInt(menuArmas);
                            Arma_IF novaArma = null;

                            switch (escolhaArma) {
                                case 1: novaArma = new Revolver(); break;
                                case 2: novaArma = new Fuzil(); break;
                                case 3: novaArma = new Desarmado(); break;
                                case 4: novaArma = new Faca(); break;
                                case 5: novaArma = new Magia(); break;
                                case 6: novaArma = new BaforadaFogo(); break;
                                default:
                                    InOut.MsgDeErro("Erro", "Arma inválida. Mantendo a atual.");
                            }

                            if (novaArma != null) {
                                p.setArma(novaArma);
                                InOut.MsgDeInformacao(p.getNome(), "Agora está equipado com " + novaArma.getClass().getSimpleName());
                            }
                            break;
                        case 0:
                            acoes = false;
                            break;
                        default:
                            InOut.MsgDeErro("Opção Inválida", "Selecione uma ação válida.");
                    }
                } catch (AcaoInvalidaException e) {
                    // Tratamento obrigatório de Exceção personalizado
                    InOut.MsgDeErro("AÇÃO INVÁLIDA: " + p.getNome(), e.getMessage());
                }
            }
        }
    }
}
