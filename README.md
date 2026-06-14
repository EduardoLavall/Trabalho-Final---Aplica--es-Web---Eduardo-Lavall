# Trabalho Final - Aplicacoes Web

Projeto Spring Boot com os endpoints solicitados no PDF do trabalho.

## Endpoints

`GET /aluno`

Retorna:

```text
Nome: Joao da Silva
Curso: Sistemas de Informacao
```

`GET /professor`

Retorna:

```text
Professor: Ana Paula Canal
Disciplina: Sistemas Operacionais
```

`GET /calculadora?a=10&b=5&operacao=soma`

Operacoes aceitas:

- `soma`
- `subtracao`
- `multiplicacao`
- `divisao`

## Executar

Se o Maven estiver instalado na maquina:

```bash
mvn spring-boot:run
```

A aplicacao sobe em `http://localhost:8080`.
