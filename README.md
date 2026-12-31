# Simulador de Aprovação de Crédito — Java

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![CLI](https://img.shields.io/badge/Interface-CLI-181717?style=for-the-badge)

Aplicação de linha de comando (CLI) desenvolvida em **Java** que simula a análise de aprovação de crédito e parcelamento de compras com base no perfil financeiro do cliente.

O projeto foi construído com o objetivo de praticar fundamentos da linguagem aplicados a regras de negócio reais, como constantes (`final`), operadores de atribuição composta, expressões booleanas combinadas e entrada/saída formatada no terminal.

---

## ⚙️ Funcionalidades

- Leitura interativa de **salário mensal**, **valor da compra**, **quantidade de parcelas**, status do **nome limpo** e perfil **VIP** via `Scanner`.
- Ajuste automático do valor final utilizando **operadores de atribuição composta** (`*=`) para desconto VIP ou juros.
- Validação do limite de comprometimento de renda (**30%** do salário mensal).
- Decisão de aprovação combinando **operadores lógicos** (`&&` e `||`).
- Saída formatada em reais (`R$ %.2f`) com `System.out.printf`.

---

## 📋 Regras de Negócio

| Regra | Condição / Fórmula |
| :--- | :--- |
| **Cliente VIP** | Desconto de `5%` (`valorFinal *= 0.95`) |
| **Cliente não VIP** | Juros de `10%` (`valorFinal *= 1.10`) |
| **Limite da Parcela** | Até `30%` do salário mensal (`final double LIMITE_COMPROMETIMENTO = 0.30`) |
| **Critério de Aprovação** | `(valorParcela <= limiteMaximo) && (nomeLimpo \|\| vip)` |

---

## 🛠️ Conceitos Praticados

- Tipos primitivos (`double`, `int`, `boolean`)
- Constantes com `final`
- Operadores de atribuição composta (`*=`)
- Operadores relacionais e lógicos (`<=`, `&&`, `||`)
- Estruturas condicionais (`if` / `else`)
- Entrada e saída formatada no console (`Scanner` e `printf`)
