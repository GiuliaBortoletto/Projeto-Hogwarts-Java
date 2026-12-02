# Hogwarts Registry

Sistema acadêmico de cadastro de personagens do universo de Harry Potter, desenvolvido em Java 25 com Maven, Swing e MySQL.

## Funcionalidades

- Cadastro de trouxas, alunos, professores e funcionários bruxos.
- Formulário dinâmico conforme a categoria selecionada.
- Persistência em MySQL e consulta dos registros cadastrados.
- Validação de idade, nome, gênero, ceticismo (1–10) e ano escolar (1–7).

## Diagrama de classes

![Diagrama UML](docs/diagrama.svg)

## Orientação a objetos

`Pessoa` é a superclasse abstrata que contém nome, idade e gênero. `Trouxa` e `Bruxo` herdam seus atributos. `Bruxo` também é abstrata e possui três subclasses concretas: `Aluno`, `Professor` e `Funcionario`, com ano escolar, disciplina e cargo, respectivamente. `Casa` e `Sangue` são enums. Os atributos privados e getters demonstram encapsulamento; os construtores utilizam `super` e o método `getTipo()` é sobrescrito pelas classes concretas, demonstrando polimorfismo.

`RepositorioPessoa` é uma interface Java que define as operações de cadastro e consulta. `PessoaDAO` implementa esse contrato usando JDBC e PreparedStatement. `Conexao` centraliza a conexão. `TelaCadastro` é a interface gráfica Swing, e `Main` inicia a aplicação.

## Banco de dados

O arquivo `schema.sql` cria o banco `hogwarts` e a tabela `pessoa`. Foi utilizada uma tabela única para representar a hierarquia, com a coluna `tipo` identificando a subclasse e campos não aplicáveis armazenados como NULL.

## Como executar

Pré-requisitos: JDK 25, Maven e MySQL 8.0.16 ou superior.

1. Execute `schema.sql` no MySQL Workbench ou com `mysql -u root -p < schema.sql`.
2. Configure as variáveis de ambiente no terminal (Linux):

```bash
export DB_URL='jdbc:mysql://localhost:3306/hogwarts'
export DB_USER='root'
read -rs -p 'Senha MySQL: ' DB_PASSWORD; export DB_PASSWORD; echo
```

No PowerShell, use `$env:DB_URL`, `$env:DB_USER` e `$env:DB_PASSWORD` para configurar os mesmos valores localmente. Não publique senhas no Git.

3. Na raiz do projeto, execute:

```bash
mvn compile exec:java
```

Também é possível abrir o `pom.xml` no IntelliJ como projeto Maven, configurar as variáveis de ambiente na configuração de execução e executar `Main.java`.

4. Escolha a categoria, preencha o formulário, clique em Cadastrar e consulte os registros.

## Publicação

Crie um repositório público vazio no GitHub chamado `hogwarts-registry` e execute na raiz do projeto:

```bash
git init
git add .
git commit -m "Implementa cadastro do mundo bruxo"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/hogwarts-registry.git
git push -u origin main
```

Projeto acadêmico não oficial, inspirado no universo fictício de Harry Potter.
