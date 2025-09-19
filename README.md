# Projeto Cinema - UNIFACISA

Sistema de gerenciamento de cinema, com controle de salas, filmes, usuários, bilhetes e assentos. Desenvolvido em **Java Spring Boot**, utilizando **JPA/Hibernate** e **MySQL**.

---

## 💻 Tecnologias

- Java 17+
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok
- Jackson (JSON)
- Maven
- Insomnia (para testes de API)

---

## 📦 Estrutura de Entidades

### 1. Usuário (`Usuario`)
- **Atributos:** `id`, `nome`, `idade`, `email` (único)
- **Relacionamentos:**
  - 1 usuário → N bilhetes (`@OneToMany`)

### 2. Filme (`Filme`)
- **Atributos:** `id`, `titulo`, `duracao`, `classificacao`, `genero`
- **Relacionamentos:**
  - N filmes → N salas (`@ManyToMany`)
  - 1 filme → N bilhetes (`@OneToMany`)

### 3. Sala (`Sala`)
- **Atributos:** `id`, `numero`, `capacidade`, `tipo` (`2D`, `3D`)
- **Relacionamentos:**
  - N salas → N filmes (`@ManyToMany`)
  - 1 sala → N assentos (`@OneToMany`)

### 4. Bilhete (`Bilhete`)
- **Atributos:** `id`, `preco`, `tipo` (`INTEIRO`, `MEIA`)
- **Relacionamentos:**
  - 1 bilhete → 1 usuário (`@ManyToOne`)
  - 1 bilhete → 1 filme (`@ManyToOne`)
  - 1 bilhete → 1 assento (`@OneToOne`)

### 5. Assento (`Assento`)
- **Atributos:** `id`, `codigo` (ex: A1), `status` (ocupado/livre)
- **Relacionamentos:**
  - 1 assento → 1 sala (`@ManyToOne`)
  - 1 assento → 1 bilhete (`@OneToOne`)

---

## 🔄 Relações

| Entidade 1 | Tipo      | Entidade 2 | Observação                         |
|------------|-----------|------------|-----------------------------------|
| Usuario    | 1 → N     | Bilhete    | Cada usuário pode ter vários bilhetes |
| Filme      | 1 → N     | Bilhete    | Cada bilhete pertence a 1 filme      |
| Sala       | N → N     | Filme      | Sala pode ter vários filmes e vice-versa |
| Bilhete    | 1 → 1     | Assento    | Cada bilhete reserva um assento      |
| Assento    | N → 1     | Sala       | Cada assento pertence a uma sala     |

---

## ⚡ API Endpoints

### Usuários
- `GET /usuarios` → Listar todos usuários  
- `POST /usuarios` → Criar usuário  
- `DELETE /usuarios/{id}` → Deletar usuário  

**Exemplo POST:**
```json
{
  "nome": "Marina",
  "idade": 30,
  "email": "marina@mail.com"
}


2. Filme (Filme)

Atributos: id, titulo, duracao, classificacao, genero

Relacionamentos:

N filmes → N salas (@ManyToMany)

1 filme → N bilhetes (@OneToMany)

3. Sala (Sala)

Atributos: id, numero, capacidade, tipo (2D, 3D)

Relacionamentos:

N salas → N filmes (@ManyToMany)

1 sala → N assentos (@OneToMany)

4. Bilhete (Bilhete)

Atributos: id, preco, tipo (INTEIRO, MEIA)

Relacionamentos:

1 bilhete → 1 usuário (@ManyToOne)

1 bilhete → 1 filme (@ManyToOne)

1 bilhete → 1 assento (@OneToOne)

5. Assento (Assento)

Atributos: id, codigo (ex: A1), status (ocupado/livre)

Relacionamentos:

1 assento → 1 sala (@ManyToOne)

1 assento → 1 bilhete (@OneToOne)

🔄 Relações
Entidade 1	Tipo	Entidade 2	Observação
Usuario	1 → N	Bilhete	Cada usuário pode ter vários bilhetes
Filme	1 → N	Bilhete	Cada bilhete pertence a 1 filme
Sala	N → N	Filme	Sala pode ter vários filmes e vice-versa
Bilhete	1 → 1	Assento	Cada bilhete reserva um assento
Assento	N → 1	Sala	Cada assento pertence a uma sala
⚡ API Endpoints
Usuários

GET /usuarios → Listar todos usuários

POST /usuarios → Criar usuário

DELETE /usuarios/{id} → Deletar usuário

Exemplo POST:

{
  "nome": "Marina",
  "idade": 30,
  "email": "marina@mail.com"
}

Filmes

GET /filmes → Listar todos filmes

POST /filmes → Criar filme

Exemplo POST:

{
  "titulo": "Vingadores: Ultimato",
  "duracao": 181,
  "classificacao": 14,
  "genero": "Ação"
}

Salas

GET /salas → Listar todas salas

POST /salas → Criar sala

Exemplo POST:

{
  "numero": 1,
  "capacidade": 50,
  "tipo": "2D",
  "filmes": [{ "id": 3 }]
}

Bilhetes

GET /bilhetes → Listar todos bilhetes

POST /bilhetes → Criar bilhete

Exemplo POST:

{
  "preco": 20.0,
  "tipo": "MEIA",
  "usuarios": { "id": 1 },
  "filmes": { "id": 3 }
}

Assentos

GET /assentos → Listar todos assentos

POST /assentos → Criar assento

Exemplo POST:

{
  "codigo": "A1",
  "status": true,
  "sala": { "id": 8 },
  "bilhete": { "id": 2 }
}

🔧 Observações

Relacionamentos bidirecionais usam @JsonIgnore para evitar duplicações de JSON.

Enum TipoSala → "2D" ou "3D".

Enum TipoBilhete → "INTEIRO" ou "MEIA".
