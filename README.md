# Questão 3 — Sistema de Pagamentos (Padrão Adapter)

**Instituição:** Instituto Federal de Pernambuco (IFPE) — Campus Belo Jardim  
**Disciplina:** Padrões de Projetos Orientados a Objetos  
**Atividade:** Lista de Exercícios Avaliativa II  

---

## 📋 Sobre o Problema

Um sistema de comércio eletrônico atualmente processa pagamentos utilizando a interface legada `MPay` (fornecedor MercadoPapo), referenciada em diversas classes já em produção. Com a necessidade de migrar para um novo provedor (PayPal), que exige exclusivamente objetos do tipo `PPay`, surgiu uma incompatibilidade de interfaces.

Para evitar alterações arriscadas em dezenas de classes existentes e sem poder modificar o código dos fornecedores externos, aplicou-se o padrão de projeto estrutural **Adapter** (*Object Adapter*) por meio da classe `MPayToPPayAdapter`.

---

## 🏗️ Estrutura do Projeto

```text
pagamento/
├── MPay.java                 # Interface do fornecedor legado (Adaptee)
├── MpayImpl.java             # Implementação concreta do pagamento legado
├── PPay.java                 # Interface esperada pelo novo fornecedor (Target)
├── MPayToPPayAdapter.java    # Adaptador que implementa PPay e encapsula MPay (Adapter)
└── MainPagamento.java        # Classe cliente de teste com o método testPPay(PPay)
```

---

## 🤖 Documentação do Uso de IA e Ajustes Realizados

Conforme as diretrizes da atividade, a Inteligência Artificial foi utilizada como guia passo a passo. Abaixo estão registrados os prompts utilizados, as limitações encontradas nas respostas iniciais e os ajustes realizados pela dupla:

### 1. Prompts Utilizados
1. *"Quais são os passos para integrar um sistema legado MPay a uma nova interface PPay usando Adapter sem alterar classes existentes?"*
2. *"Como estruturar um Object Adapter em Java que implemente PPay e delegue chamadas para um objeto MPay?"*
3. *"Como criar uma classe de teste em Java com o método estático testPPay(PPay pp) usando o adapter?"*

### 2. Ajustes sobre as Sugestões da IA
* **Uso de Composição em vez de Herança:** A IA inicialmente sugeriu estratégias que envolviam modificar assinaturas ou usar herança múltipla (inviável em Java). Ajustamos a solução para o modelo **Object Adapter**, fazendo `MPayToPPayAdapter` implementar `PPay` e receber uma instância de `MPay` via injeção no construtor (`private final MPay mpay`).
* **Compatibilização de Tipos e Formatos:** A IA gerou mapeamentos diretos de *getters* e *setters* sem considerar diferenças de representação entre as interfaces. Ajustamos manualmente:
  * **Data de validade:** `MPay` separa mês (`getCardExpMonth()`) e ano (`getCardExpYear()`), enquanto `PPay` espera uma única string em `getCardExpMonthDate()`. O adaptador passou a concatenar (`MM/AAAA`) na leitura e dividir (`split("/")`) na escrita.
  * **Código de segurança (CVV):** `MPay` trabalha com `Short` e `PPay` exige `Integer`. Incluímos conversão segura (`intValue()` / `shortValue()`) com tratamento para valores nulos.

---

## 📜 Histórico de Evolução (Commits)

1. `chore: adiciona classes base MPay, MpayImpl e PPay do sistema de pagamento` — Inclusão dos arquivos originais do `pagamento.zip` sem modificações.
2. `feat: implementa MPayToPPayAdapter para compatibilizar MPay com PPay` — Criação do adaptador com tradução de métodos, datas e tipos numéricos.
3. `feat: adiciona classe MainPagamento com metodo testPPay para validar o adapter` — Simulação completa demonstrando um objeto `MpayImpl` sendo processado como `PPay`.

---

## ▶️ Como Executar

```bash
javac pagamento/*.java
java pagamento.MainPagamento
```
