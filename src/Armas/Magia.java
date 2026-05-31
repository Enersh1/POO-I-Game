package Armas;

import Jogo.InOut;

public class Magia implements Arma_IF {
    @Override
    public void usarArma(){
        InOut.MsgDeAviso("Usando Arma [Unique: Mago]", "Atirando com Magia: Zap!");
    }
}
