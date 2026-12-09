# Controle de Estoque - Clínica Veterinária

Sistema de console em Java para controle de estoque de uma clínica veterinária. O gestor se identifica no início e, depois, acessa um menu para cadastrar e listar produtos.

## Funcionalidades

- Identificação do gestor (nome, idade, cargo e código de acesso)
- Consulta do endereço da loja pelo CEP, usando a API [ViaCEP](https://viacep.com.br/)
- Menu principal no terminal
  - Cadastrar produto (nome, quantidade e preço)
  - Listar produtos cadastrados
- Persistência dos dados em arquivo

## Tecnologias

- Java
- Maven
- API ViaCEP
- Persistência em arquivo

## Estrutura do projeto

```
src/main/java/
├── Menu.java               # Fluxo principal e menu no console
├── ApiCep.java             # Integração com a API ViaCEP
├── PersistenciaDados.java  # Leitura e gravação dos produtos em arquivo
├── Produto.java            # Modelo de produto (nome, quantidade, preço)
└── gestor.java             # Modelo do gestor (nome, idade, cargo, CEP)
```

## Como executar

## Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/maarcoxsl/Controle_EstoqueVeterinaria.git
   cd Controle_EstoqueVeterinaria
   ```
2. Compile o projeto:
   ```bash
   mvn compile
   ```
3. Execute a classe `Menu` pela sua IDE (por exemplo, IntelliJ IDEA).

> O projeto usa `void main()` sem declaração de classe, recurso que exige uma versão recente do Java (21 ou superior, com preview habilitado). Confira a versão configurada no `pom.xml`.

## Como usar

1. Informe nome, idade, cargo e código de acesso.
2. Informe o CEP da loja para consultar o endereço.
3. No menu, digite:
   - `1` para cadastrar um produto
   - `2` para listar os produtos
   - `Sair` para encerrar

## Status

Em desenvolvimento. Próximos passos:

- Salvar o produto no arquivo ao cadastrar
- Validar as entradas do usuário
- Adicionar edição e remoção de produtos (CRUD completo)

## Autor

**Marcos Silva Lima**
GitHub: [@maarcoxsl](https://github.com/maarcoxsl)
