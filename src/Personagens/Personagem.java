// CLASSE ABSTRATA

package Personagens;

import Armas.Arma_IF;
import Jogo.InOut;
import excecoes.AcaoInvalidaException;

public abstract class Personagem {
    private int Velocidade; // modificador relacionado a quão rápido o Personagem terá turno para agir
    private String nome;
    private Arma_IF arma;

    public Personagem(int velocidade, String nome, Arma_IF arma){
        this.Velocidade = velocidade;
        this.nome = nome;
        this.arma = arma;
    }

    // GETTERS & SETTERS

    // Métodos
    // método abstrato, cada personagem se desenha de uma forma diferente
    public abstract void desenhar();

    // Usar InOut para exibir balão de fala do personagem
    public void falar(String fala){
        InOut.MsgDeInformacao(getNome(), fala);
    }
    // Movimento de corrida padrão
    public void correr() throws AcaoInvalidaException {
        InOut.MsgDeInformacao(getNome(), "Correndo...");
    }
    // lança exceção para todos os outros personagens
    public void voar() throws AcaoInvalidaException{
        throw new AcaoInvalidaException(getNome() + " nao pode voar!");
        // Por padrão não pode voar, Dragão irá sobrescrever este método
    }
    // chama arma.usarArma()
    public void arma(){
        arma.usarArma();
    }

    // Velocidade
    public int getVelocidade(){
        return Velocidade;
    }
    public void setVelocidade(int velocidade){
        Velocidade = velocidade;
    }

    // Nome
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    // Arma
    public Arma_IF getArma(){
        return arma;
    }
    public void setArma(Arma_IF arma){
        this.arma = arma;
    }
}
