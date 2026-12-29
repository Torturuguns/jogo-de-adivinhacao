# Jogo de Adivinhação Numérica

Aplicação de console desenvolvida em Java que implementa a lógica de um jogo clássico de adivinhação numérica. O sistema gera um número inteiro pseudoaleatório no intervalo de 1 a 100 e orienta o usuário por meio de feedbacks condicionais até o acerto ou a desistência da partida.

## Funcionalidades

- **Geração Aleatória:** Sorteio dinâmico de um número inteiro entre 1 e 100 a cada execução.
- **Feedback Direcionado:** Validação de entrada que informa se o valor alvo é maior ou menor que o palpite inserido.
- **Controle de Fluxo:** Opção interativa ao final de cada tentativa incorreta para prosseguir ou encerrar a sessão, revelando o número sorteado em caso de desistência.

## Tecnologias e Requisitos

- **Linguagem:** Java (JDK 8 ou superior)
- **APIs Nativas:** `java.util.Random` (geração numérica) e `java.util.Scanner` (leitura de entrada padrão)

## Instalação e Execução

### Via Terminal

1. Clone o repositório para a sua máquina local:
   ```bash
   git clone https://github.com
   ```
2. Acesse o diretório do projeto:
   ```bash
   cd jogo-de-adivinhacao
   ```
3. Compile o código-fonte:
   ```bash
   javac src/Main.java
   ```
4. Execute a aplicação:
   ```bash
   java -cp src Main
   ```

### Via IDE (IntelliJ IDEA)

1. Abra o projeto no **IntelliJ IDEA**.
2. Localize o arquivo `Main.java` na árvore de diretórios (`src/Main.java`).
3. Execute o método `main` utilizando o atalho `Shift + F10` (Windows/Linux) ou `Ctrl + R` (macOS).

## Estrutura do Projeto

```text
├── src/
│   └── Main.java    # Ponto de entrada e lógica principal da aplicação
└── README.md        # Documentação do projeto
```

## Autor

Desenvolvido por **Torturuguns** — [GitHub](https://github.com)

## Licença

Este projeto está sob a licença MIT. Sinta-se à vontade para utilizá-lo e modificá-lo para fins de estudo.
