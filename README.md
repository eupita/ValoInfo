# ValoInfo

Site de informacoes sobre o jogo Valorant, feito com Spring Boot. Mostra os personagens em um carrossel e tem sistema de cadastro e login.

## Tecnologias

- Java 17
- Spring Boot 3 (Web, Data JPA, Validation)
- Thymeleaf
- PostgreSQL
- BCrypt para criptografar senhas
- Docker
- Render (hospedagem)

## Estrutura do projeto

- `controller`: recebe as requisicoes da tela
- `service`: regras de cadastro e login
- `repository`: acesso ao banco com JPA
- `model`: entidades Personagem e ContaRiot
- `config`: seguranca (BCrypt) e dados iniciais

## Como rodar com Docker

    docker build -t valoinfo .
    docker run -p 8080:8080 \
      -e DATABASE_URL=jdbc:postgresql://host:5432/valoinfo \
      -e DATABASE_USER=usuario \
      -e DATABASE_PASSWORD=senha \
      valoinfo

Depois abra http://localhost:8080

## Variaveis de ambiente

| Variavel | Para que serve |
| --- | --- |
| DATABASE_URL | endereco JDBC do PostgreSQL |
| DATABASE_USER | usuario do banco |
| DATABASE_PASSWORD | senha do banco |
| PORT | porta do servidor (o Render define sozinho) |
| ADMIN_NICK | opcional: nick do administrador |
| ADMIN_SENHA | opcional: senha do administrador |

## Site publicado

https://SEU-SITE.onrender.com

## Autor

João Victor Pita