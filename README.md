# atile
Tech Test

## Swagger
http://localhost:8080/swagger-ui/index.html

## Env
Por esse ser um teste técnico, o conteúdo do arquivo env.js é o seguinte:
```
const ENV = {
    API_URL: 'http://localhost:8080/tickets'
};
```

## Como Executar o Projeto

Este projeto foi dividido em duas partes: Back-end (API REST em Java) e Front-end (HTML/JS). Siga os passos abaixo para testar a aplicação localmente.

### Pré-requisitos
Certifique-se de ter instalado em sua máquina:
* **Java 17** ou superior

### Rodando o Back-end (API REST)
O Back-end foi construído com Spring Boot e utiliza um banco de dados em memória (H2). Nenhuma configuração extra de banco de dados é necessária.

- Com o terminal, esteja no local onde o arquivo gradlew está (atile/ticket).
- Execute o comando para rodar o gradle: ```./gradlew bootRun```
- Para executar os testes unitários execute: ```./gradlew test```
- Para ver com o swagger, acesse: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

### Execute o Front-end
- Vá para a pasta frontend-ticket e clique duas vezes em index.html