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

1. Clone o repositório:
