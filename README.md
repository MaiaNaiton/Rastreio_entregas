# 🛵 Controle de Turno e Km Rodado (Entregas)

> 🚧 **Status do Projeto:** Em desenvolvimento...

Aplicação desenvolvida em Java para auxiliar entregadores e motoristas de aplicativo a controlar a quilometragem percorrida, os ganhos por quilômetro e o lucro líquido ao final de cada turno de trabalho.

## 🚀 Funcionalidades Já Implementadas
* **Cálculo de Distância Percorrida:** Calcula o total rodado com base na quilometragem inicial (`kmIni`) e final (`kmFim`) do odômetro.
* **Rendimento por Km:** Calcula quanto cada quilômetro rodado rendeu (`saldoTurno / rodou`).
* **Controle de Abastecimento e Lucro Líquido:** Verifica se houve abastecimento durante o turno e desconta o valor gasto com combustível do saldo bruto.
* **Registro de Rotas:** Armazena a quantidade de rotas/entregas realizadas no turno.

## 📌 Próximos Passos (Em andamento)
* [ ] Criar interface interativa no terminal usando `Scanner` para entrada de dados pelo usuário.
* [ ] Formatar os valores monetários (`R$`) com duas casas decimais (`String.format` / `DecimalFormat`).
* [ ] Calcular o ganho médio por rota realizada (`saldoTurno / numRotas`).
* [ ] Armazenar o histórico de múltiplos turnos usando arrays ou listas (`ArrayList`).

## 🛠️ Tecnologias e Conceitos Aplicados
* **Linguagem:** Java
* **Programação Orientada a Objetos (POO):** Classes, objetos, encapsulamento (`private`), construtores e *Getters/Setters*.
* **Versionamento:** Git e GitHub

## ▶️ Como executar o projeto

1. Clone este repositório:
   ```bash
   git clone https://github.com
   ```

2. Acesse a pasta do projeto:
   ```bash
   cd NOME-DO-REPOSITORIO
   ```

3. Compile e execute a classe principal:
   ```bash
   javac -d bin src/*.java
   java -cp bin Main
   ```
