package Armas;

import Jogo.InOut;

public class Faca implements Arma_IF{
    @Override
    public void usarArma(){
        InOut.MsgDeAviso("Usando Arma", "Atacando com Faca: Shlink");
    }
}