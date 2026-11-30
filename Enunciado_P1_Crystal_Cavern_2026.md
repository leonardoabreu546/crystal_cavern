# CRYSTAL CAVERN

**Escola Superior de Tecnologias e Gestão**  
**Universidade da Madeira**  
Ano Letivo 2026/2027

- **Curso:** Curso Técnico Superior Profissional em Tecnologias e Programação de Sistemas de Informação
- **Ano/Semestre:** 2.º Ano / 1.º Semestre
- **Unidade Curricular:** Arquitetura de Dispositivos
- **Entrega:** Ver datas por turma
- **Docente:** David Jardim
- **Época:** Normal

## Enunciado

Considere um jogo de computador a 2 dimensões em que o jogador controla um mineiro numa mina. O objetivo é recolher cristais enquanto evita pedras e criaturas que caem do teto. O mineiro pode deslocar-se para a esquerda e para a direita, saltar e lançar uma ferramenta para afastar as criaturas.

Para o desenvolvimento deste projeto será utilizada a framework [LibGDX](https://libgdx.badlogicgames.com/). Juntamente com o enunciado será disponibilizado um template para o projeto. O jogo deverá incluir, pelo menos, as seguintes classes:

- **Game** – classe principal onde toda a lógica do jogo será implementada
- **AnimatedSprite** – classe abstrata para representar os elementos animados do jogo
- **Player** – classe concreta para representar o mineiro
- **FallingItem** – classe abstrata para representar os elementos que caem
- **Crystal** – classe concreta para representar os cristais recolhíveis
- **Rock** – classe concreta para representar as pedras que causam dano
- **Creature** – classe concreta para representar as criaturas perigosas
- **Tool** – classe concreta para representar a ferramenta lançada pelo jogador
- **ItemManager** – classe que irá representar e gerir a lista de cristais, pedras e criaturas
- **Animator** – classe para animar as spritesheets dos elementos do jogo
- **BackgroundManagement** – classe para definir o fundo do ecrã do jogo
- **HUD** – classe para apresentar a vida, pontuação e cristais recolhidos

A classe `AnimatedSprite` deverá possuir os atributos `animator`, posição X e Y, `boundingBox` do tipo `Rectangle` e `collided`, que indica se o objeto colidiu com outro elemento. Deverá ainda disponibilizar os métodos `create`, `update`, `render` e `collidedWith`.

Os cristais, pedras e criaturas surgem no topo do ecrã em posições aleatórias e deslocam-se para baixo. O jogador recebe pontos ao recolher cristais e ao atingir criaturas com a ferramenta. O contacto com uma pedra ou criatura reduz a vida do jogador. Os elementos que saírem do ecrã deverão ser removidos.

## Condições de fim do jogo

O jogo termina em 2 situações:

- O jogador recolhe 10 cristais (vitória)
- A vida do jogador chega a zero (derrota)

## Organização e entrega

O projeto deverá ser realizado individualmente ou em grupos de, no máximo, 2 elementos. A entrega será efetuada através de um formulário a designar, num ficheiro ZIP sem binários, com a seguinte nomenclatura:

`P1_numero_aluno1_numero_aluno2`

O trabalho deverá ser apresentado oralmente e será sujeito a discussão individual, que poderá influenciar a avaliação até 50%.

Tendo em conta a notação UML, desenhe o diagrama de classes representando as classes implementadas e as relações entre as mesmas (composição, herança, etc.). **(1 valor)**

## PARTE 1

- Implemente as classes necessárias para representar os elementos do jogo, aplicando os conceitos de herança e polimorfismo. Todas as classes possuem atributos e métodos idênticos: onde deverão ser declarados e implementados? **(2 valores)**
- Na classe `Player` implemente os métodos necessários para controlar a posição do mineiro para a esquerda e para a direita, respeitando os limites do ecrã. **(1 valor)**
- Implemente o salto do jogador e a interação com o terreno. **(1 valor)**
- Implemente o lançamento da ferramenta com a tecla espaço. **(1,5 valores)**
- Implemente as classes `Tool` e `Creature` e defina o comportamento da criatura quando atingida pelo projétil. **(1,5 valores)**
- Utilize a classe `Animator` para animar o jogador e os elementos do jogo. **(1 valor)**
- Utilize a classe `BitmapFont` para apresentar no ecrã a vida, a pontuação e o número de cristais recolhidos. **(1 valor)**
- Utilize a classe `Rectangle` para definir as bounding boxes e verificar as colisões. **(1 valor)**

## PARTE 2

- Implemente a classe `ItemManager` para conter cristais, pedras e criaturas, organizados por tipo ou pontuação através de um `Comparator`. **(2 valores)**
- Na classe `ItemManager`, implemente o código necessário para que, de 2 em 2 segundos (utilize `TimerTask`), seja criado aleatoriamente um cristal, uma pedra ou uma criatura. A posição e a velocidade deverão ser aleatórias. **(2 valores)**
- Atualize a posição dos elementos e remova das listas os que saírem do ecrã. **(1 valor)**
- Implemente o código necessário para gerir as colisões:
  - Colisão entre o jogador e um cristal: remover o cristal e atualizar a pontuação e o total recolhido. **(1,5 valores)**
  - Colisão entre o jogador e uma pedra ou criatura: reduzir a vida do jogador. **(1 valor)**
  - Colisão entre a ferramenta e uma criatura: remover a criatura e atualizar a pontuação. **(1 valor)**
- Utilize a classe `BitmapFont` para apresentar uma mensagem de vitória ao recolher 10 cristais ou uma mensagem de derrota quando a vida chegar a zero. Permita iniciar uma nova ronda. **(0,5 valores)**

## Avaliação e data de entrega

Os valores indicados totalizam **20 valores**.

- **Turma A:** 07/12/2026
- **Turma B:** 10/12/2026
