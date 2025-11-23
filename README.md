Sistema de Agendamento para Escritório de Advocacia

Projeto de Curricularização – Fatec São José do Rio Preto

📌 Sobre o Projeto

Este projeto consiste no desenvolvimento de um **MPV (Mínimo Produto Viável)** para gestão de um escritório de advocacia.
O sistema permite organizar e centralizar informações sobre:

* Clientes (Pessoa Física e Jurídica)
* Advogados
* Secretárias
* Agendamentos
* Histórico de Consultas

O objetivo é facilitar o agendamento e o controle de atendimento entre secretárias, clientes e advogados, mantendo os dados armazenados de forma organizada e segura.

---

🎯 Funcionalidades do Sistema

Cadastro

* Cadastro de clientes (PF e PJ)
* Cadastro de advogados
* Cadastro de secretárias

Agendamentos

* Registrar consulta com data, hora, cliente e advogado(s)
* Alterar e atualizar o status da consulta
* Consultar agendamentos filtrando por:

  * cliente
  * advogado
  * secretária
  * data
  * status

Histórico

* Registrar histórico de cada consulta
* Consultar históricos por cliente ou advogado

Relatórios

* Relatório de agendamentos
* Relatório de históricos de consultas

---

🧠 Modelagem do Banco de Dados

O sistema possui um modelo robusto com tabelas relacionadas, entre elas:

* `Pessoas`
* `Clientes`
* `Pessoas_fisicas`
* `Pessoas_juridicas`
* `Advogados`
* `Secretarias`
* `Agendamentos`
* `Historicos_consultas`
* `Advogado_agendamento` *(tabela N-N entre advogado e agendamento)*

Diagrama Entidade Relacionamento (DER)

Representa todos os relacionamentos utilizados no sistema, incluindo o relacionamento muitos-para-muitos entre advogados e agendamentos.

---

💻 Tecnologias Utilizadas

Linguagem e Ferramentas

* **Java SE** (Modelagem das classes)
* **SQL Server** (Banco de dados relacional)
* **VSCode**
* **Git & GitHub**

---

📂 Estrutura do Projeto (Model)

```
/model
 ├── Pessoa.java
 ├── Cliente.java
 ├── PessoaFisica.java
 ├── PessoaJuridica.java
 ├── Advogado.java
 ├── Secretaria.java
 ├── Agendamento.java
 ├── AdvogadoAgendamento.java
 └── HistoricoConsulta.java
```

Cada classe segue o padrão:

* Atributos privados
* Construtores
* Métodos getters e setters

---

📁 Classe N para N – AdvogadoAgendamento

```java
public class AdvogadoAgendamento {

    private int advogadoId;
    private int agendamentoId;

    public AdvogadoAgendamento() {
    }

    public AdvogadoAgendamento(int advogadoId, int agendamentoId) {
        this.advogadoId = advogadoId;
        this.agendamentoId = agendamentoId;
    }

    public int getAdvogadoId() {
        return advogadoId;
    }

    public void setAdvogadoId(int advogadoId) {
        this.advogadoId = advogadoId;
    }

    public int getAgendamentoId() {
        return agendamentoId;
    }

    public void setAgendamentoId(int agendamentoId) {
        this.agendamentoId = agendamentoId;
    }

}
```

---

🗄️ Script de Banco de Dados

O repositório inclui:

* Criação do banco de dados
* Criação de todas as tabelas com chaves primárias e estrangeiras
* Inserts com dados para testes

---

👨‍👩‍👧‍👦 Equipe

Projeto desenvolvido por alunos da Fatec São José do Rio Preto:

* José Eduardo Gonçalves Sbroggio Pereira
* Maria Carolina Fernandes
* Maria Eduarda Pereira da Silva
* Henry dos Santos Ribeiro

---

📚 Objetivos Educacionais

Este projeto foi desenvolvido como parte do processo de aprendizado nas disciplinas:

* Banco de Dados
* Linguagens de Programação I
* Engenharia de Software
* Gestão de Equipes

Ele proporciona experiência prática em:

* Análise de requisitos
* Modelagem de software
* Desenvolvimento com boas práticas
* Trabalho em equipe
* Documentação de projeto

---

📝 Licença

Projeto desenvolvido para fins acadêmicos.
Uso livre para estudo e aprimoramento.

---
