```mermaid
classDiagram
    %% Relacionamentos de Herança (Generalização)
    Personagem <|-- Soldado
    Personagem <|-- General
    Personagem <|-- LutSUMO

    %% Relacionamentos de Realização (Implementação da Interface)
    Arma_IF <|.. Revolver
    Arma_IF <|.. Fuzil
    Arma_IF <|.. Desarmado

    %% Relacionamento de Associação
    Personagem --> Arma_IF : associação

    class Personagem {
        <<abstract>>
        -Arma_IF arma
        +desenhar()*
        +falar()
        +arma()
        +setArma(Arma_IF)
    }

    class Soldado {
        +desenhar()
    }

    class General {
        +desenhar()
    }

    class LutSUMO {
        +desenhar()
    }

    class Arma_IF {
        <<interface>>
        +usarArma()
    }

    class Revolver {
        +usarArma()
    }

    class Fuzil {
        +usarArma()
    }

    class Desarmado {
        +usarArma()
    }

    %% Nota explicativa representando o balão de delegação
    note for Personagem "public void arma() {\n    arma.usarArma();\n}\n(delegação)"
```

# Análise de Arquitetura e Estrutura - JogoDesenvolvido

Este documento fornece uma análise detalhada da estrutura e arquitetura do projeto **JogoDesenvolvido**, projetado com base nos requisitos da atividade prática sobre Greenfoot e Programação Orientada a Objetos (POO), especificamente herança, interfaces e polimorfismo.

---

## 🏗️ Padrões de Projeto & Decisões Arquiteturais

O projeto utiliza conceitos fundamentais de POO e padrões estruturais do GoF (Gang of Four) para atingir alta flexibilidade, extensibilidade e coesão. A seguir, explicamos as principais escolhas arquiteturais:

### 1. Padrão Strategy (Estratégia)
A modelagem do uso de armas nos personagens não é feita por herança rígida (como ter classes `SoldadoComFuzil`, `SoldadoComRevolver`), o que geraria uma explosão de classes (problema de acoplamento de $O(m \times n)$).
Em vez disso, utilizamos o **Padrão Strategy**:
* **Interface `Arma_IF`**: Representa a estratégia abstrata de ataque.
* **Classes Concretas (`Revolver`, `Fuzil`, `Desarmado`, `Faca`, `Magia`, `BaforadaFogo`)**: Representam as diferentes estratégias de ataque.
* **Contexto (`Personagem`)**: Possui uma referência dinâmica do tipo `Arma_IF`. Através do método `setArma(Arma_IF)`, a arma pode ser trocada em tempo de execução.

> [!TIP]
> **Analogia do mundo real**: Imagine um guerreiro que carrega um coldre. Ele pode colocar qualquer ferramenta no coldre (uma espada, um machado ou ficar de mãos vazias). A ação de atacar depende exclusivamente da ferramenta atualmente presente no coldre, não da biologia do guerreiro.

### 2. Delegação (Delegation Pattern)
O método `arma()` na classe `Personagem` não implementa lógica de ataque. Ele simplesmente delega a responsabilidade para o objeto de estratégia encapsulado:
```java
public void arma() {
    arma.usarArma();
}
```
Isso mantém o princípio de responsabilidade única (Single Responsibility Principle) e desacopla a lógica do personagem da lógica de uso de cada arma.

### 3. Herança vs Composição
* **Herança (Is-A / É-Um)**: Usada para especializar os tipos de personagens que possuem naturezas distintas e comportamentos de desenho próprios (`Soldado`, `General`, `lutSUMO`, `Mago`, `DragaoAlado`).
* **Composição (Has-A / Tem-Um)**: Usada para acoplar armas aos personagens (`Personagem` *tem uma* `Arma_IF`). Isso confere dinamicidade ao sistema.

### 4. Tratamento de Exceções & Extensibilidade de Comportamentos
Nem todos os personagens compartilham de todas as ações. Por exemplo:
* Um `DragaoAlado` pode voar, mas não pode correr (anda no ar).
* Os demais personagens terrestres podem correr, mas não podem voar.

Para resolver este cenário sem violar grosseiramente o contrato de herança, a classe abstrata `Personagem` define:
* `correr()`: Comportamento padrão de corrida para personagens terrestres. Sobrescrito pelo `DragaoAlado` para disparar uma exceção.
* `voar()`: Lança a exceção `AcaoInvalidaException` por padrão. Sobrescrito exclusivamente por `DragaoAlado`.

```java
// Na classe Personagem (comportamento padrão)
public void voar() throws AcaoInvalidaException {
    throw new AcaoInvalidaException(getNome() + " nao pode voar!");
}
```
Isso demonstra o uso de **exceções de negócio** customizadas (`AcaoInvalidaException`) para o controle de fluxo de regras de jogo de forma robusta, impedindo estados inválidos.

---

## 📊 Diagrama de Classes (Mermaid)

Abaixo está o mapeamento completo do projeto em um diagrama de classes Mermaid. Ele demonstra a hierarquia dos personagens, a implementação da interface de armas, e as associações entre os módulos do jogo.

```mermaid
classDiagram
    class Personagem {
        <<abstract>>
        -int Velocidade
        -String nome
        -Arma_IF arma
        +Personagem(int velocidade, String nome, Arma_IF arma)
        +desenhar() void*
        +falar(String fala) void
        +correr() void
        +voar() void
        +arma() void
        +getVelocidade() int
        +setVelocidade(int velocidade) void
        +getNome() String
        +setNome(String nome) void
        +getArma() Arma_IF
        +setArma(Arma_IF arma) void
    }

    class Soldado {
        +Soldado(int velocidade, String nome, Arma_IF arma)
        +desenhar() void
        +correr() void
    }

    class General {
        +General(int velocidade, String nome, Arma_IF arma)
        +desenhar() void
        +correr() void
    }

    class lutSUMO {
        +lutSUMO(int velocidade, String nome, Arma_IF arma)
        +desenhar() void
        +correr() void
    }

    class Mago {
        +Mago(int velocidade, String nome, Arma_IF arma)
        +desenhar() void
        +correr() void
    }

    class DragaoAlado {
        +DragaoAlado(int velocidade, String nome, Arma_IF arma)
        +desenhar() void
        +voar() void
        +correr() void
    }

    class Arma_IF {
        <<interface>>
        +usarArma() void
    }

    class Revolver {
        +usarArma() void
    }

    class Fuzil {
        +usarArma() void
    }

    class Desarmado {
        +usarArma() void
    }

    class Faca {
        +usarArma() void
    }

    class Magia {
        +usarArma() void
    }

    class BaforadaFogo {
        +usarArma() void
    }

    class AcaoInvalidaException {
        +AcaoInvalidaException(String mensagem)
    }

    class JogoDesenvolvido {
        +main(String[] args) void
    }

    class InOut {
        +leString(String frase) String
        +leByte(String frase) byte
        +leShort(String frase) short
        +leInt(String frase) int
        +leLong(String frase) long
        +leFloat(String frase) float
        +leDouble(String frase) double
        +leChar(String frase) char
        +MsgDeErro(String cabecalho, String frase) void
        +MsgDeInformacao(String cabecalho, String frase) void
        +MsgSemIcone(String cabecalho, String frase) void
        +MsgDeAviso(String cabecalho, String frase) void
    }

    class ArtManager {
        +getAsciiArt(String fileName) String
    }

    class GameBackground {
        +GameBackground()
    }

    Personagem <|-- Soldado
    Personagem <|-- General
    Personagem <|-- lutSUMO
    Personagem <|-- Mago
    Personagem <|-- DragaoAlado

    Arma_IF <|.. Revolver
    Arma_IF <|.. Fuzil
    Arma_IF <|.. Desarmado
    Arma_IF <|.. Faca
    Arma_IF <|.. Magia
    Arma_IF <|.. BaforadaFogo

    Personagem o-- Arma_IF : "arma"
    Personagem ..> AcaoInvalidaException : "throws"
    JogoDesenvolvido --> Personagem : "instancia e controla"
    JogoDesenvolvido --> GameBackground : "inicializa"
    GameBackground --> ArtManager : "usa para recursos"
    Personagem ..> InOut : "usa para interacao"
    JogoDesenvolvido ..> InOut : "usa para menus"
```

---

## 🔍 Detalhes de Implementação Atual

O projeto atual foi totalmente implementado atendendo aos critérios da Atividade 02 ("Jogo Modelado"):
1. **Faca**: Implementada e integrada no menu de seleção de armas.
2. **Mago / Magia**: O mago Merlin inicia com Magia ("Zap!") como arma padrão.
3. **DragaoAlado / BaforadaFogo**: Personagem implementado com voo liberado, corrida travada e arte ASCII de dragão.
4. **InOut**: Todas as janelas de diálogo do JOptionPane estão integradas em `InOut.java`.
5. **JFrame de Background**: Implementado em `GameBackground.java`, que cria uma janela contínua premium com gradiente de fallback caso a imagem `background.png` não esteja disponível, rodando em paralelo ao menu textual guiado por diálogos.
6. **Exceções**: `AcaoInvalidaException` é disparada quando ações incongruentes são executadas e capturada no loop principal para exibir um alerta visual informativo em vez de quebrar o programa.
