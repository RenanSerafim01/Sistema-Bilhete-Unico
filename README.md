# 🚌 Simulador de Sistema - Bilhete Único

Um simulador de sistema de bilhetagem eletrônica (inspirado no Bilhete Único da SPTrans) desenvolvido em Java. 

## 📖 Sobre o Projeto

Este projeto teve início como um exercício prático de laboratório durante a graduação em Sistemas de Informação. O objetivo inicial era compreender a interação básica entre classes e objetos. 

Com o intuito de aprofundar meus estudos e consolidar boas práticas de desenvolvimento de software, refatorei e expandi o escopo original da aula. A versão atual implementa regras de negócios mais robustas, proteção de dados e gerenciamento dinâmico de memória, simulando um ambiente mais próximo da realidade corporativa.

## ⚙️ Competências Técnicas Aplicadas

Durante o aprimoramento deste projeto, as seguintes práticas e conceitos de Programação Orientada a Objetos (POO) foram implementados:

* **Encapsulamento:** Proteção do estado interno dos objetos (como o saldo do bilhete), garantindo que modificações ocorram apenas através de métodos validados.
* **Composição de Objetos:** Estruturação onde a classe `BilheteUnico` gerencia uma referência independente para a classe `Usuario`.
* **Estruturas de Dados Dinâmicas:** Substituição de Arrays estáticos por `ArrayList` (`java.util.List`), permitindo o cadastro ilimitado e dinâmico de usuários em tempo de execução.
* **Tipagem Segura com Enums:** Criação da estrutura `TipoTarifa` (Comum, Estudante, Professor) para garantir a integridade dos dados e facilitar a manutenção dos multiplicadores de cálculo.
* **Validação de Regras de Negócio:** Implementação de travas de segurança (ex: bloqueio de recargas com valores negativos e validação de saldo no momento da catraca).

## 🚀 Funcionalidades

O sistema roda via console e oferece as seguintes operações:

1.  **Cadastrar novo bilhete:** Vincula um usuário (Nome, CPF e Tipo de Tarifa) a um novo número de bilhete gerado aleatoriamente. Valida CPFs duplicados.
2.  **Carregar bilhete:** Adiciona créditos ao saldo do usuário, mediante validação do valor.
3.  **Consultar saldo:** Exibe o saldo atual vinculado a um CPF.
4.  **Passar na catraca:** Simula o uso do transporte, calculando o desconto com base no tipo de tarifa (ex: meia-tarifa para estudantes) e debitando do saldo se houver fundos suficientes.
5.  **Listar todos os usuários:** Exibe um relatório de todos os clientes cadastrados e seus respectivos saldos.

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java (JDK)
* **Paradigma:** Orientação a Objetos

## 💻 Como Executar

1.  Clone este repositório:
    ```bash
    git clone https://github.com/RenanSerafim01/Sistema-Bilhete-Unico.git
    ```
2.  Importe o projeto na sua IDE de preferência (IntelliJ IDEA, Eclipse, VS Code).
3.  Execute a classe `Main.java` localizada no pacote `exercicio03` (ou no pacote correspondente da sua estrutura).
4.  Interaja com o menu diretamente pelo terminal da IDE.

---
*Desenvolvido para fins de estudo e aprimoramento contínuo em engenharia de software.*
