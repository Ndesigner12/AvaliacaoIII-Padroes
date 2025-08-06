# Padrões utilizados

## 1. State

### Justificativa
A classe BoletimProva necessitava de comportamentos específicos dado o estado atual da prova. 

Através do padrão State será possível retirar as várias condicionais if/else que realizavam a tomada de decisão, delegando a lógica do processamento para o estado atual. Para alterar o comportamento interno de BoletimProva não seria mais necessário realizar alterações futuras no código de BoletimProva, podendo criar novas classes que representem os novos estados. 

### Papéis da solução

* Client:
  * AppAvaliacao3
* Context:
  * BoletimProva
* State: 
  * FaseProva
* ConcreteStates:
  * PreProva
  * MomentoLargada
  * Pista
  * PosProva

## 2. Chain of Responsibility (CoR)

### Justificativa
A classe Apurador precisava de maior flexibilidade na configuração das regras de uma prova, que necessitavam ser mais desacopladas e independentes.

Utilizando o padrão CoR é possível criar cadeias de validação em que regras podem ser adicionadas, removidas e reordenadas em tempo de execução, sem alterar a estrutura do Apurador, além das mesmas serem autocontidas e independentes entre si. Novas regras podem ser criadas implementando novos handlers.

### Papéis da solução

* Client: 
  * AppAvaliacao3
* Handler: 
  * RegraApuradora
* ConcreteHandlers:
  * RegraTempoChegada
  * RegraTempoMaximo
  * RegraPrismaOrdem
  * RegraPrismasRegistrados
  * RegraPenalidadeAtrasos

OBS: A classe Apuradora foi renomeada para RegraApuradora para melhor legibilidade do código
