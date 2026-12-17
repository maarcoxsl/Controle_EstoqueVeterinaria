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
   - Para abrir os diagramas, basta baixar o projeto e entrar na pasta compactada. Obs: os arquivos .drawio só é possivel visualizar pelo propio draw.io
   - Ou veja a seguir:
   - 1 Diagrama de classes
   - <img width="742" height="614" alt="image" src="https://github.com/user-attachments/assets/45673d6b-91e4-4cbe-a36b-05ea460eb280" />
   - 2 Casos de uso
   - <img width="640" height="461" alt="image" src="https://github.com/user-attachments/assets/5bc8a3ab-3ca2-4c51-a714-26463656179e" />

   
## Listagem de requisitos do software
**ESCOLA SUPERIOR DE TECNOLOGIA**

**GRADUAÇÃO EM ENGENHARIA DE SOFTWARE**

 **TESTE DE PERFORMANCE:** 

**ALUNO: Marcos Silva Lima**

**E-MAIL:**

**marcos.slima@al.infnet.edu.br**

TP Projeto de bloco

O sistema de cadastro de alunos.

O sistema de cadastro  de produtos para a clínica veterinária busca facilitar o agendamento de consultas, além de registrar informações de clientes ele será criado não para atender os clientes, mas, funcionários e os proprietários, permitindo agendamento de consultas mais simplificadas e organizadas, tornando um trabalho mais automatizado.

Requisitos do software :

- RF01 \- O usuário poderá se cadastrar no sistema,fornecendo as informações iniciais necessárias descrevendo informações como, idade, função etc.

- RF02 \- O usuário terá como cadastrar produtos da clínica em que trabalha, sendo em, quantidade,nome e se for necessário: preço.  
    
- RF03 \- Será possível que o usuário consiga ver o que foi  mantido permanentemente através de uma implementação de persistência de dados.  
    
- RF04 \- Mesmo que seja funcionário é necessário que seja maior de 18 anos.




