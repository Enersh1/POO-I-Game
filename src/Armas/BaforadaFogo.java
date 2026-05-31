package Armas;

import Jogo.ArtManager;
import Jogo.InOut;

public class BaforadaFogo implements Arma_IF {
    @Override
    public void usarArma() {
        InOut.MsgDeAviso("Usando Arma [Unique: Dragão]", "Atacando com Baforada de Fogo: FFFFFFFire");
        String art = ArtManager.getAsciiArt("baforada");
        System.out.println("\n\n\n");
        System.out.println(art);
    }
}