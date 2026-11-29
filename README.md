# 🍔 Ctrl+Alt+Burguer

### Ctrl + Alt + Fome? Reinicie!

O **Ctrl+Alt+Burguer** é um sistema de Ponto de Venda (PDV) desenvolvido em Java para uma hamburgueria fictícia. O projeto foi criado com o objetivo de aplicar conceitos de programação orientada a objetos, organização de classes, estruturas de dados e lógica de programação em uma aplicação prática executada diretamente pelo terminal.

O sistema permite gerenciar produtos, clientes, vendedores e estoque, além de realizar vendas, controlar quantidades disponíveis, calcular valores e apresentar recibos e relatórios.

## 🎯 Objetivos do projeto

- Desenvolver um sistema de PDV utilizando Java.
- Aplicar conceitos de Programação Orientada a Objetos (POO).
- Trabalhar com classes, objetos, construtores e encapsulamento.
- Utilizar estruturas de dados como `HashMap` e `ArrayList`.
- Implementar operações de cadastro, busca e listagem.
- Desenvolver um fluxo de vendas integrado ao controle de estoque.
- Praticar organização de código, integração entre classes e trabalho em equipe.

## ⚙️ Funcionalidades

### 🍔 Gerenciamento de produtos
- Cadastro de novos produtos.
- Busca de produtos pelo código identificador.
- Listagem dos produtos cadastrados.
- Organização por nome, código, preço e categoria.
- Verificação de códigos duplicados.

### 👥 Gerenciamento de clientes
- Cadastro de clientes com nome, CPF e telefone.
- Busca de clientes pelo CPF.
- Listagem dos clientes cadastrados.
- Verificação de CPF duplicado.

### 👨‍🍳 Gerenciamento de vendedores
- Cadastro de vendedores com nome, código e telefone.
- Busca de vendedores pelo código identificador.
- Listagem dos vendedores cadastrados.
- Verificação de códigos duplicados.

### 📦 Controle de estoque
- Consulta da quantidade disponível de cada produto.
- Cadastro de estoque inicial.
- Adição de novas quantidades ao estoque.
- Verificação de disponibilidade antes da venda.
- Baixa automática dos produtos após a confirmação da venda.
- Impedimento de operações com quantidades inválidas.

### 🛒 Sistema de vendas
- Adição de produtos ao carrinho por código.
- Definição da quantidade de cada produto.
- Visualização dos itens adicionados.
- Cálculo automático do subtotal.
- Verificação de estoque disponível.
- Identificação do cliente pelo CPF.
- Identificação do vendedor pelo código.
- Finalização ou cancelamento da venda.

### 🧾 Recibos
- Exibição da data e horário da venda.
- Identificação do cliente e do vendedor.
- Apresentação dos produtos e respectivas quantidades.
- Exibição dos valores unitários e subtotais.
- Apresentação dos valores de imposto e comissão.

### 📊 Relatórios
O sistema disponibiliza relatórios para consulta de:

- Produtos cadastrados.
- Quantidades disponíveis no estoque.
- Clientes cadastrados.
- Vendedores cadastrados.

### 💰 Cálculos da venda
O projeto utiliza regras acadêmicas para demonstrar cálculos financeiros:

- Comissão do vendedor: 5%.
- Imposto acadêmico: 25%.
- Cálculo do subtotal dos produtos.

**Observação:** as taxas são utilizadas exclusivamente para fins didáticos e não representam cálculos tributários reais. Na implementação atual, o imposto e a comissão são apresentados separadamente no recibo, enquanto o total a pagar permanece igual ao subtotal.

## 🍟 Cardápio

O catálogo inicial conta com 10 produtos, divididos em três categorias:

**Hambúrgueres**
- Bug Simples — R$ 19,00
- Ctrl+Cheddar — R$ 23,90
- Alt+Fome — R$ 25,90
- Stack Overflow — R$ 29,90
- Blue Screen — R$ 32,90

**Acompanhamentos**
- Batata.exe — R$ 12,90
- Onion 404 Rings — R$ 15,00

**Bebidas**
- Coca-Cola 350ml — R$ 6,00
- Guaraná Antarctica 350ml — R$ 5,50
- Água mineral 500ml — R$ 3,50

Os produtos possuem códigos identificadores, preços e categorias, permitindo sua localização e utilização nas operações de venda.

## 🛠️ Tecnologias e ferramentas

- **Java:** linguagem utilizada no desenvolvimento do sistema.
- **Scanner:** leitura das informações digitadas pelo usuário.
- **HashMap:** armazenamento e localização de registros por identificadores.
- **ArrayList:** organização dos itens do carrinho e das vendas.
- **LocalDateTime:** registro da data e do horário das vendas.
- **VS Code:** ambiente de desenvolvimento.
- **Git e GitHub:** versionamento e colaboração durante o desenvolvimento.

## 📂 Organização do projeto

O código está organizado em pacotes, separando as responsabilidades de cada parte do sistema.

```text
src/
│
├── Main.java
│
├── cliente/
│   ├── Cliente.java
│   └── CadastroCliente.java
│
├── vendedor/
│   ├── Vendedor.java
│   └── CadastroVendedor.java
│
├── produto/
│   ├── Produto.java
│   └── Catalogo.java
│
├── estoque/
│   └── Estoque.java
│
├── venda/
│   ├── Carrinho.java
│   ├── ItemCarrinho.java
│   ├── Venda.java
│   └── Recibo.java
│
└── menu/
    ├── MenuPrincipal.java
    ├── MenuProduto.java
    ├── MenuCliente.java
    ├── MenuVendedor.java
    ├── MenuEstoque.java
    ├── MenuVenda.java
    └── MenuRelatorio.java
```

### Organização das responsabilidades

| Pacote | Responsabilidade |
|---|---|
| `cliente` | Representação e gerenciamento dos clientes. |
| `vendedor` | Representação e gerenciamento dos vendedores. |
| `produto` | Representação e gerenciamento dos produtos. |
| `estoque` | Controle das quantidades disponíveis. |
| `venda` | Carrinho, itens, processamento da venda e recibo. |
| `menu` | Interação com o usuário e navegação pelo sistema. |

A classe `Main.java` é responsável por iniciar a aplicação, chamando o menu principal.

## 💾 Armazenamento dos dados

O projeto utiliza estruturas de dados em memória, como `HashMap` e `ArrayList`, para armazenar e manipular as informações durante a execução.

Os cadastros iniciais de produtos, clientes e vendedores são carregados pelo próprio código. O estoque também recebe quantidades iniciais na inicialização do sistema.

**Importante:** atualmente, o projeto não possui banco de dados nem persistência em arquivos. Portanto, os novos cadastros e as alterações realizadas durante a execução não são preservados após o encerramento do programa.

## 🚀 Como executar o projeto

1. Tenha o Java e uma IDE compatível instalados.
2. Clone ou baixe o repositório.
3. Abra a pasta do projeto no VS Code.
4. Localize o arquivo `Main.java`, dentro do pacote `src`.
5. Execute o método `main()` para iniciar o sistema.
6. Utilize as opções apresentadas no terminal para navegar pelas funcionalidades.

## 👥 Desenvolvimento em equipe

O projeto foi desenvolvido em equipe, com foco na colaboração, divisão de responsabilidades e integração das funcionalidades.

Durante o desenvolvimento, foram trabalhados conceitos de organização de código, comunicação entre classes, resolução de problemas e testes das funcionalidades implementadas.

## 📚 Finalidade acadêmica

O Ctrl+Alt+Burguer possui finalidade educacional e busca consolidar conhecimentos de programação Java por meio do desenvolvimento de uma aplicação prática.

O projeto permite explorar conceitos fundamentais de orientação a objetos, estruturas de dados, validações, laços de repetição, condicionais e integração entre diferentes módulos de um sistema.

## 📌 Status do projeto

**Concluído.
Projeto acadêmico finalizado, com as funcionalidades propostas implementadas.**

---

### 🍔 Ctrl+Alt+Burguer

*Ctrl + Alt + Fome? Reinicie!*
