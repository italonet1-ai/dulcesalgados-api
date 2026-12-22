# Dulce Salgados API

API para uma empresa de venda de doces e salgados.

## Tecnologias
- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Lombok

## Como rodar
1. Crie o banco: `CREATE DATABASE dulcesalgados;`
2. Defina a variável de ambiente `DB_PASSWORD` com a senha do PostgreSQL.
3. Execute a classe `ApiApplication`.

## Endpoints
| Método | Endereço | Função |
|---|---|---|
| POST | /produtos | Cadastrar |
| GET | /produtos | Listar |
| GET | /produtos/{id} | Buscar por id |
| PATCH | /produtos/{id}/desativar | Desativar |

## Exemplo de cadastro
`POST /produtos`

```json
{
  "nomeProduto": "Coxinha",
  "descricao": "Coxinha de frango",
  "categoriaProduto": "SALGADOS",
  "precoUnidade": 6.50,
  "estoque": 30
}
```

Categorias aceitas: `DOCES` e `SALGADOS`.