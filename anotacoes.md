![img.png](imagens/img.png)

![img_1.png](imagens/img_1.png)
- Code Fragility: é quando o código falha em outros lugares cada vez que uma parte é alterada.
- Code Rigidity: cada mudança desencadeia uma série de mudanças em outros módulos.
- Technical Debt: consequência de priorizar entrega rápida sobre qualidade de software por longos períodos de tempo.

#### Escolha:
- Qualidade do software x Entrega rápida

![img_2.png](imagens/img_2.png)

#### A dívida tećnica, se não controlada, cresce até inviabilizar o projeto financeiramente:
![img_3.png](imagens/img_3.png)
(por exemplo, com refatoração)

#### Existe também o custo de resposta ao cliente:

![img_4.png](imagens/img_4.png)

#### A dívida técnica acumula com o tempo e é necessário pagá-la todo mês, independente de quão boa seja a equipe:

![img_5.png](imagens/img_5.png)

### 5 princípios SOLID:
##### 1) Single Responsibility Principle
##### 2) Open Closed Principle
##### 3) Liskov Substitution Principle
##### 4) Interface Segregation Principle
##### 5) Dependency Inversion Principle

- Benefícios de escrever código SOLID:
  - É fácil de manter e raciocinar sobre ele;
  - Mudar o código é rápido e tem um nível de risco mínimo;
  - O código é altamente manutenível por longos períodos de tempo;
  - É econômico, isto é, as mudanças tem um baixo custo;
- Outras formas de manter bom código:
  - Refatoração constante;
  - Design patterns;
  - Testes unitários (TDD);


##### 1) Single Responsibility Principle
- Cada função, classe ou módulo deve ter um e somente um motivo (responsabilidade)
para mudar. (A classe deve ser responsável por uma coisa só).
- Responsabilidades:
  - Regras de negócio (cada regra em uma classe);
  - Interface de Usuário (cada tela em uma classe);
  - Persistência (cada persistência em uma classe);
  - Logging;
  - Orchestration: um componente que coordena outros componentes;
  - Pessoas: são atores de mudança (???)
- Hábito importante como desenvolvedor: identificar os motivos de mudança nos 
componentes e reduzir a apenas um.
- Por que usar? 
  - Deixa o código mais fácil de entender, corrigir e manter.
  - Deixa classe menos acopladas e mais resilientes à mudanças.
  - Mantém a fragilidade e a ridigez do códig em níveis mínimos.
  - Deixa o código mais testável ('we obtain a more testable design').

#### Identificando múltiplas razões para mudar:
Exemplos:
1) If, else, switch: mover para métodos.
2) Métodos monstros: quebrar em vários métodos ou classes que façam só uma coisa.
3) Classes God: fazer classes que visam atingir um objetivo só, os métodos trabalhando para atingir esse um único objetivo.
4) Classe que outros setores usam: gerar uma interface ou método abstrado ou um generateReportHR() e generateReportManagement(), por exemplo:
![img.png](img.png)
6) Exemplo que aplica o SRP:
![img_1.png](img_1.png)
- nome explícito, métodos focados na responsabilidade e propósito de fazer logs.

