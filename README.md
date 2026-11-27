# 📚 Sistema de Biblioteca (Java)

Sistema de console em Java para gerenciar o empréstimo de livros de uma biblioteca. O programa permite listar livros disponíveis, realizar empréstimos, cadastrar livros, autores e clientes, além de buscar e consultar o histórico de empréstimos.

Projeto desenvolvido como exercício de **Programação Orientada a Objetos**, explorando encapsulamento, coleções, streams e organização em camadas simples.

---

## ✨ Funcionalidades

- 📖 **Listar livros disponíveis** para empréstimo
- 🤝 **Realizar empréstimo** de um livro (com registro de cliente)
- ↩️ **Devolver livro** (reativa a disponibilidade)
- ➕ **Cadastrar** novos livros, autores e clientes em tempo real
- 🔍 **Buscar livros** por título ou autor
- 👤 **Consultar histórico** de empréstimos por cliente
- 📋 **Listar clientes** cadastrados
- 🚪 **Menu interativo** com despedida ao sair

---

## 🧱 Estrutura do Projeto
biblioteca/
├── src/
│ ├── Autor.java # Representa um autor (id, nome, data de nascimento)
│ ├── Livro.java # Representa um livro (id, título, autor, disponibilidade)
│ ├── Cliente.java # Representa um cliente (id, nome, email)
│ ├── Emprestimo.java # Representa um empréstimo (livro, cliente, datas)
│ ├── Biblioteca.java # Camada de domínio: gerencia as listas e regras
│ └── Main.java # Ponto de entrada + menu interativo
├── .gitignore
└── README.md

## 🛠️ Tecnologias

- **Java 17+** (usa `record`-friendly syntax, streams e `switch` com arrow)
- **IntelliJ IDEA** (projeto criado como *Java Application*)
- **Git + GitHub** para versionamento
- Sem dependências externas — apenas a biblioteca padrão do Java (`java.time`, `java.util`)

---

## ▶️ Como executar

### Pré-requisitos
- JDK 17 ou superior instalado (`java -version` deve funcionar)
- IntelliJ IDEA (ou qualquer IDE Java) — opcional

### Pelo IntelliJ
1. Abra o projeto (`File > Open` → selecione a pasta `biblioteca`).
2. Aguarde o IntelliJ indexar.
3. Abra o arquivo `Main.java` e clique no ▶️ ao lado de `public static void main`.
4. Interaja pelo console que aparece na parte inferior da tela.

🖥️ Exemplo de uso
===== BIBLIOTECA =====
1 - Ver livros disponíveis
2 - Emprestar livro
3 - Cadastrar novo livro
4 - Cadastrar cliente
5 - Cadastrar autor
6 - Buscar livro (por título/autor)
7 - Listar clientes
8 - Histórico de um cliente
9 - Devolver livro
0 - Sair
Opção: 2

--- Livros disponíveis ---
[1] Dom Casmurro              — Machado de Assis     (disponível)
[2] Memórias Póstumas         — Machado de Assis     (disponível)
[3] 1984                      — George Orwell        (disponível)
Id do livro que deseja emprestar: 3
Seu nome: Ana Souza
Seu email: ana@email.com

✔ Empréstimo realizado com sucesso!
Empréstimo #1 | 1984 -> Ana Souza | 2026-11-27T14:20:00 | devolução: pendente
O projeto já vem com dados de exemplo (6 livros e 3 autores) carregados pelo método Biblioteca.seed(), para você poder testar de imediato.

🗺️ Roadmap / Melhorias futuras
□ Adicionar gênero e ano de publicação aos livros
□ Filtrar listagem por gênero ou data de cadastro
□ Persistência em arquivo (JSON/CSV) ou banco de dados (SQLite)
□ Validação de email no cadastro de cliente
□ Transformar o menu de console em uma API REST com Spring Boot
□ Escrever testes unitários com JUnit 5
