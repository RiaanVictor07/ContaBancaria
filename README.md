# Sistema de Contas Bancárias

Projeto Java desenvolvido como desafio de estudo, aplicando os conceitos de **Programação Orientada a Objetos (POO)**: herança, encapsulamento, abstração e polimorfismo.

## 📋 Descrição

O sistema simula o funcionamento básico de um banco fictício, permitindo a criação de contas correntes e poupanças, com operações de depósito, saque e rendimento.

## 🗂️ Estrutura do Projeto

```
src/
├── Conta/
│   ├── ContaBancaria.java     (classe abstrata)
│   ├── ContaCorrente.java     (herda de ContaBancaria)
│   └── ContaPoupanca.java     (herda de ContaBancaria)
└── Teste/
    └── Main.java               (classe de testes)
```

## 🏦 Classes

### `ContaBancaria` (abstrata)
Classe base que define o comportamento comum a todas as contas.

**Atributos protegidos:**
- `numeroConta` (int)
- `titular` (String)
- `saldo` (double)

**Métodos:**
- `depositar(double valor)` — adiciona valor ao saldo, com validação de valor positivo.
- `sacar(double valor)` — remove valor do saldo, com validação de saldo suficiente.
- Getters e setters para os atributos (exceto `setSaldo`, que não é exposto para preservar o encapsulamento — o saldo só muda via `depositar`/`sacar`).

> Por ser abstrata, `ContaBancaria` não pode ser instanciada diretamente — apenas suas subclasses.

### `ContaCorrente extends ContaBancaria`
Conta com direito a cheque especial.

**Atributo próprio:**
- `limiteChequeEspecial` (double)

**Comportamento sobrescrito:**
- `sacar(double valor)` — permite saque além do saldo, até o limite de `saldo + limiteChequeEspecial`. Informa ao usuário quando o cheque especial é utilizado.

### `ContaPoupanca extends ContaBancaria`
Conta com rendimento mensal.

**Atributo próprio:**
- `taxaRendimento` (double, em formato decimal — ex: `0.01` = 1%)

**Método próprio:**
- `aplicarRendimento()` — calcula o rendimento sobre o saldo atual e o adiciona à conta.

## ▶️ Como executar

1. Compile os arquivos dentro do pacote `Conta` e `Teste`.
2. Execute a classe `Teste.Main`, que instancia uma `ContaCorrente` e uma `ContaPoupanca`, realiza operações de depósito, saque e rendimento, e imprime os saldos no console.

```bash
javac Conta/*.java Teste/*.java
java Teste.Main
```

## 🧠 Conceitos aplicados

| Conceito | Onde aparece |
|---|---|
| Encapsulamento | Atributos `protected`/`private` com getters/setters, sem `setSaldo` público |
| Herança | `ContaCorrente` e `ContaPoupanca` estendem `ContaBancaria` |
| Abstração | `ContaBancaria` é uma classe abstrata |
| Polimorfismo | Sobrescrita (`@Override`) do método `sacar()` na `ContaCorrente` |
| Variáveis | Atributos numéricos, texto e controle de saldo |

## 🔧 Possíveis melhorias futuras

- Adicionar tratamento de exceções customizadas (ex: `SaldoInsuficienteException`).
- Registrar histórico de transações (extrato).
- Adicionar testes unitários (JUnit).
- Validar dados de entrada no construtor (ex: taxa de rendimento negativa).
