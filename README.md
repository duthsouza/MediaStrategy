# 🎓 Padrão de Projeto Strategy – Cálculo de Médias em Java

Este projeto é uma implementação do **Design Pattern Strategy**, conforme solicitado na disciplina de **Engenharia de Software / Padrões de Projeto**.  
O objetivo é aplicar o padrão para permitir **a troca de algoritmos de cálculo de média em tempo de execução**, sem usar estruturas condicionais (`if/else` ou `switch`).

---

## ✅ Objetivo

Criar um sistema que calcule a média final de um aluno utilizando duas estratégias diferentes:

| Estratégia           | Fórmula da Média       | Critério de Aprovação    |
|----------------------|------------------------|--------------------------|
| Média Aritmética     | (P1 + P2) / 2          | Média >= 5.0             |
| Média Geométrica     | √(P1 × P2)             | Média >= 7.0             |

A escolha da estratégia deve ser flexível e configurável durante a execução do sistema (**runtime**).

---

## 🛠️ Tecnologias Utilizadas

- Java (JDK 8+)
- Padrão Strategy (GoF)
- IntelliJ IDEA / Eclipse / NetBeans
- Git e GitHub para versionamento

---

## 🧱 Estrutura do Projeto

src/
└── br/
└── padroes/
└── strategy/
├── app/
│ └── Main.java
├── strategy/
│ ├── MediaStrategy.java
│ ├── Aritmetica.java
│ └── Geometrica.java
└── model/
└── Disciplina.java

---

## 🔧 Como Executar

### Compilar
```bash
javac -d out src/br/padroes/strategy/**/*.java
Executar
bash
Copy code
java -cp out br.padroes.strategy.app.Main
🚀 Exemplo de Saída
yaml
Copy code
=== MÉDIA ARITMÉTICA ===
Disciplina: Engenharia de Software | P1: 10.00 | P2: 4.00 | Média: 7.00 | Situação: Aprovado

=== MÉDIA GEOMÉTRICA ===
Disciplina: Engenharia de Software | P1: 10.00 | P2: 4.00 | Média: 6.32 | Situação: Reprovado
🧩 Aplicação do Padrão Strategy
O padrão Strategy permite definir uma família de algoritmos, encapsulá-los e torná-los intercambiáveis. Ele separa o algoritmo do contexto que o utiliza.

Papel no Strategy	Classe no Projeto
Strategy (Interface)	MediaStrategy
Concrete Strategies	Aritmetica, Geometrica
Context	Disciplina
Cliente	Main

✅ Benefícios do Strategy Aplicado
✔️ Elimina if/else ou switch para selecionar algoritmo
✔️ Facilita a extensão (Open/Closed Principle)
✔️ Torna o código flexível e fácil de manter
✔️ Permite trocar o cálculo em tempo de execução

✍️ Autor
Projeto desenvolvido para fins acadêmicos.

Aluno: Eduardo Silva Souza
Curso: Análise e Desenvolvimento de Sistemas
Faculdade: FATEC
Disciplina: Engenharia de Software 3
Ano: 2025

📄 Licença
Este projeto é de uso educativo e livre para estudo.
