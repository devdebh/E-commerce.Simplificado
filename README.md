# 🛍 E-commerce Simplificado
![DIO](https://img.shields.io/badge/DIO-blue?style=for-the-badge&logo=java) ![Santander](https://img.shields.io/badge/SANTANDER-red?style=for-the-badge) ![Java](https://img.shields.io/badge/Java-yellow?style=for-the-badge&logo=coffeescript)

## 📌  Sobre o projeto

Este projeto, chamado **E-commerce.Simplificado**, foi desenvolvido como parte de um exercício de **autoaprendizagem** com o objetivo de aplicar e consolidar os principais **padrões de projeto GoF** em um sistema de e-commerce simplificado. O sistema simula um fluxo completo de compra, integrando serviços essenciais como **notificação, envio, estoque, pagamento, processamento de pedidos** e **cálculo de frete**.

O projeto destaca três padrões fundamentais:
- **Facade**: para simplificar a interação com múltiplos subsistemas.
- **Singleton**: para garantir uma única instância de conexão com o banco de dados.
- **Strategy**: para permitir a troca dinâmica de algoritmos de cálculo de frete.

A estrutura modular e bem organizada reflete um entendimento claro de separação de responsabilidades, encapsulamento e design orientado a objetos.

---

## 📂 Estrutura de pastas
``` bash
📂 E-commerce.Simplificado/
│
├── Facade/
│   ├── Subsistemas/
│   │   ├── ServicoDeNotificacao.java
│   │   ├── ServicoEnvio.java
│   │   ├── ServicoEstoque.java
│   │   └── ServicoPagamento.java
│   └── ProcessadorPedidos.java
│
├── Singleton/
│   └── ConexaoBancoDados.java
│
├── Strategy/
│   ├── CalculadoraFrete.java
│   ├── EstrategiaFrete.java
│   ├── FreteExpresso.java
│   ├── FreteNormal.java
│   └── RetiradaEmLoja.java
│
└── Main.java

```
---

## 🛠️ Tecnologias utilizadas
- **Java** – Linguagem de programação principal.
- **Scanner** – Para entrada de dados fornecidos pelo usuário.
- **Estruturas condicionais** (`if`) – Para validação de parâmetros.
- **Laço de repetição** (`for`) – Para exibir a contagem sequencial.
- **Tratamento de exceções** (`try, catch, finally`) –
Para lidar com erros de forma elegante.
- **Exceção personalizada** – Criação da classe `ParametrosInvalidosException` que herda de `Exception`.
- **Extends** – Uso do mecanismo de herança para estender a classe `Exception`.

---

## 🎯 Funcionalidades
✅ **Padrão Facade** – `ProcessadorPedidos` atua como uma interface simplificada para múltiplos serviços (pagamento, envio, notificação, estoque).

✅ **Padrão Singleton** – `ConexaoBancoDados` garante que apenas uma instância de conexão seja criada e reutilizada.

✅ **Padrão Strategy** – `CalculadoraFrete` permite trocar dinamicamente entre diferentes estratégias de cálculo de frete (normal, expresso, retirada em loja).

✅ Simulação de **fluxo de compra completa**: pagamento, remoção de estoque, agendamento de envio e notificação ao cliente.

✅ Cálculo de frete com **parâmetros variáveis** (peso e distância) e **troca de estratégia em tempo de execução**.


---

## 🧠 Aprendizados 
Durante o desenvolvimento deste projeto, aprimorei:
- **Java** – Linguagem de programação principal.
- **POO (Programação Orientada a Objetos)** – Aplicação de classes, métodos, atributos e encapsulamento.
- **Padrões de Projeto GoF:**
- **Facade** – Abstração de complexidade.
- Singleton** – Garantia de única instância.
- **Strategy** – Troca de algoritmos em tempo de execução.
- **Interface e herança** – Uso de interface `EstrategiaFrete` e implementações concretas (`FreteExpresso`, `FreteNormal`).
- **Modularização** – Separação lógica de funcionalidades em pacotes distintos.

Esse projeto foi um marco importante na minha trajetória: passar de conceitos teóricos para aplicações práticas com estrutura sólida e pensamento de arquitetura.

---
## ✅ Status do Projeto
✔️ Exercício em desenvolvido

📌 Tema: Singleton, Strategy e Facade

💡 Próximo passo: associar ao Spring


---
## 📜 Autor  

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/devdebh) [![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/deborahdsnascimento/)

💜 Criado com prática, dedicação e código por Déborah Nascimento
