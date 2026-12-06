BlackBattleship

Engenharia de Software — Ficha Laboratorial n.º 5

Ano letivo: 2026/2027

Identificação do aluno

* Nome: Miguel Monteiro de Aguiar
* Número de estudante: 122656
* Realização: Individual

Descrição do projeto

Este repositório contém o trabalho desenvolvido no âmbito da Ficha Laboratorial n.º 5 da unidade curricular de Engenharia de Software.

O objetivo do trabalho é aplicar técnicas de testes de caixa-preta e testes de aceitação, utilizando ferramentas de automatização de testes em aplicações Web.

Tecnologias utilizadas

* Java
* Maven
* JUnit 5
* Selenium WebDriver
* Selenide
* Allure

Estado do projeto

* Configuração inicial do projeto
* Execução dos testes Selenium fornecidos
* Criação do Product Backlog
* Implementação dos testes de aceitação
* Conversão dos testes para Selenide
* Geração dos relatórios Allure
* Gravação do vídeo de demonstraçãoProduct Backlog — BlackBattleship

Objetivo

Este Product Backlog identifica funcionalidades do jogo Batalha Naval que podem ser verificadas através de testes de aceitação automatizados.

As histórias estão organizadas por prioridade e incluem critérios de aceitação.

Histórias de utilizador

US01 — Aceder ao jogo

Prioridade: Alta

Como jogador, quero aceder à página inicial do jogo para poder começar a jogar.

Critérios de aceitação:

* A página do jogo é carregada.
* O título ou a interface principal do jogo fica visível.
* Não é apresentada uma página de erro.

US02 — Iniciar uma partida

Prioridade: Alta

Como jogador, quero iniciar uma nova partida para jogar Batalha Naval.

Critérios de aceitação:

* Existe uma opção para iniciar uma partida.
* Ao selecionar essa opção, o jogo apresenta o estado inicial.
* O tabuleiro fica disponível.

US03 — Visualizar o tabuleiro

Prioridade: Alta

Como jogador, quero visualizar o tabuleiro para identificar as posições disponíveis.

Critérios de aceitação:

* O tabuleiro é apresentado.
* As células estão organizadas numa grelha.
* As posições podem ser identificadas.

US04 — Efetuar um disparo

Prioridade: Alta

Como jogador, quero selecionar uma posição do tabuleiro adversário para tentar atingir um navio.

Critérios de aceitação:

* É possível selecionar uma célula válida.
* A jogada produz uma resposta visual.
* O estado da célula é atualizado.

US05 — Identificar um disparo falhado

Prioridade: Média

Como jogador, quero identificar os disparos que falharam para evitar repetir posições.

Critérios de aceitação:

* Um disparo na água é assinalado.
* A indicação permanece visível durante a partida.

US06 — Identificar um navio atingido

Prioridade: Média

Como jogador, quero saber quando atinjo um navio para acompanhar o progresso da partida.

Critérios de aceitação:

* Um disparo que atinge um navio apresenta uma indicação visual.
* A posição atingida mantém o seu estado.

US07 — Impedir disparos repetidos

Prioridade: Média

Como jogador, quero evitar disparar duas vezes na mesma posição para garantir a validade das jogadas.

Critérios de aceitação:

* Uma célula já utilizada é identificável.
* A repetição da jogada não deve ser contabilizada como um novo disparo válido.

US08 — Terminar a partida

Prioridade: Média

Como jogador, quero receber uma indicação quando a partida termina para saber o resultado.

Critérios de aceitação:

* O jogo identifica o fim da partida.
* O resultado é apresentado ao jogador.
* A interface indica que a partida terminou.

US09 — Reiniciar o jogo

Prioridade: Média

Como jogador, quero reiniciar o jogo para começar uma nova partida.

Critérios de aceitação:

* Existe uma opção de reinício.
* O estado da partida anterior é eliminado.
* É apresentado um novo estado inicial.

US10 — Consultar as regras

Prioridade: Baixa

Como jogador, quero consultar as regras para compreender como jogar.

Critérios de aceitação:

* As regras estão acessíveis através da interface.
* As instruções são legíveis.
* O jogador consegue regressar ao jogo.

Nota sobre a validação

As histórias representam comportamentos esperados de um jogo de Batalha Naval. A sua correspondência com a aplicação Web utilizada no trabalho deverá ser confirmada durante a exploração e implementação dos testes de aceitação.
## Execução dos testes de aceitação

O projeto utiliza Java 21, Maven, JUnit 5, Selenium WebDriver e Selenide.

### Selenium WebDriver

Executar os testes: `./mvnw test -Dtest=UserStory1Test,UserStory2Test,UserStory3Test,UserStory4Test`

### Selenide

Executar os testes: `./mvnw test -Dtest=SelenideUserStory1Test,SelenideBattleshipTest`

Na execução de 06/12/2026, os quatro testes Selenide passaram sem falhas. A aplicação Web pode apresentar comportamentos intermitentes.

### Allure

Gerar o relatório: `./mvnw allure:report`

Visualizar o relatório: `./mvnw allure:serve`

Uma cópia do relatório está disponível em `reports/allure-report/`.

### Selenium IDE

O ficheiro `TestSuite_122656.side` contém quatro cenários de aceitação. Foi criado programaticamente, não tendo sido gravado nem executado através da extensão Selenium IDE.
