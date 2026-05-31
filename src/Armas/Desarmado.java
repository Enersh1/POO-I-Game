package Armas;

import Jogo.InOut;

public class Desarmado implements Arma_IF {
    @Override
    public void usarArma(){
        InOut.MsgDeAviso("Usando Arma", "Atacando Desarmado: TUM!");
    }
}
