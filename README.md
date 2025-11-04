# Oficina Backend (Java 11, Spring Boot, H2)

CRUD da entidade **Oficina** com relacionamento **um-para-muitos** com **Carro** via **tabela de relacionamento** (`oficina_carros`). Camadas REST → Service → DAO (Repository).

## Requisitos
- Java 11
- Maven 3.8+

## Executar
```bash
mvn spring-boot:run
```
H2 console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:oficina_db` — user: `sa` — password: *(vazio)*

## Endpoints
- `GET /api/oficinas`
- `GET /api/oficinas/{id}`
- `POST /api/oficinas`
- `PUT /api/oficinas/{id}`
- `DELETE /api/oficinas/{id}`

### Exemplo JSON (POST/PUT)
```json
{
  "nome": "Oficina X",
  "endereco": "Rua Y, 100",
  "especialidade": "Mecânica Geral",
  "carros": [
    { "marca": "Ford", "modelo": "Ka", "ano": 2019, "problema": "Ruído", "diagnostico": "Correia frouxa" },
    { "marca": "Fiat", "modelo": "Uno", "ano": 2012, "problema": "Falha de partida", "diagnostico": "Bateria" }
  ]
}
```
