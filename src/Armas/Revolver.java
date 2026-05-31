package Armas;

import Jogo.InOut;
import Jogo.ArtManager;

public class Revolver implements Arma_IF {
    @Override
    public void usarArma(){
        String art = ArtManager.getAsciiArt("revolver");
        InOut.MsgDeAviso("Usando Arma", "Bang! Bang! (Ver Terminal)");
        System.out.println("\n\n\n");
        System.out.println(art);
    }
}
