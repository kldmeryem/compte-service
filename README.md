# compte-service

**Activité Pratique N°1 : Implémentation d'un micro-service**

Micro-service de gestion des comptes bancaires, développé avec Spring Boot. Il expose les comptes via une API REST, Spring Data REST, Swagger et GraphQL.

## Technologies utilisées

- Java 17
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Base de données H2 (en mémoire)
- Lombok
- Spring Data REST (avec projections)
- springdoc-openapi 2.8.13 (Swagger UI)
- ModelMapper 3.2.4
- Spring GraphQL

## Architecture du projet

```
compte-service
├── README.md
├── screenshots
├── pom.xml
└── src
    └── main
        ├── java/ma/enset/compte_service
        │   ├── Compte_ServiceApplication.java
        │   ├── entities        (Compte, TypeCompte)
        │   ├── repositories    (CompteRepository)
        │   ├── projections     (CompteProjection1, CompteProjection2)
        │   ├── dtos            (CompteRequestDTO, CompteResponseDTO)
        │   ├── mappers         (CompteMapper)
        │   ├── service         (CompteService, CompteServiceImpl)
        │   └── web             (CompteRestController, CompteGraphQLController)
        └── resources
            ├── application.properties
            └── graphql/schema.graphqls
```

## Lancer le projet

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/kldmeryem/compte-service.git
   ```
2. Ouvrir le projet dans IntelliJ IDEA (JDK 17).
3. Lancer la classe `Compte_ServiceApplication`.
4. L'application démarre sur le port **8082**.

## Points d'accès

| Description | URL |
|---|---|
| API REST | http://localhost:8082/api/comptes |
| Swagger UI | http://localhost:8082/swagger-ui/index.html |
| Spring Data REST | http://localhost:8082/rest/comptes |
| Projection mobile | http://localhost:8082/rest/comptes?projection=mobile |
| Projection web | http://localhost:8082/rest/comptes?projection=web |
| Recherche par type | http://localhost:8082/rest/comptes/search/byType?t=COURANT |
| GraphiQL | http://localhost:8082/graphiql |
| Console H2 | http://localhost:8082/h2-console |

## Travail réalisé

1. Création du projet Spring Boot (Web, Spring Data JPA, H2, Lombok)
2. Création de l'entité JPA `Compte`
3. Création de l'interface `CompteRepository` basée sur Spring Data
4. Test de la couche DAO
5. Création du web service RESTful pour gérer les comptes
6. Test du web service avec Postman
7. Génération et test de la documentation Swagger
8. Exposition d'une API RESTful avec Spring Data REST et projections
9. Création des DTOs et des Mappers
10. Création de la couche Service (métier)
11. Création d'un web service GraphQL

## Captures d'écran

### 4. Test de la couche DAO
![DAO](screenshots/01-dao-console.png)

### 6. Tests avec Postman
**GET**
![Postman GET](screenshots/02-postman-get.png)

**POST**
![Postman POST](screenshots/03-postman-post.png)

**PUT**
![Postman PUT](screenshots/04-postman-put.png)

**DELETE**
![Postman DELETE](screenshots/05-postman-delete.png)

### 7. Documentation Swagger
![Swagger](screenshots/06-swagger.png)

### 8. Spring Data REST et projections
![Spring Data REST](screenshots/07-spring-data-rest.png)

![Projection mobile](screenshots/08-projection-mobile.png)

### 9. Test du Mapper
![Mapper](screenshots/09-mapper-console.png)

### 11. GraphQL

**Requête `allComptes`**
![allComptes](screenshots/10-graphiql-allComptes.png)

**Requête `compteById`**
![compteById](screenshots/11-graphiql-compteById.png)

**Mutation `addCompte`**
![addCompte](screenshots/12-graphiql-addCompte.png)

**Mutation `updateCompte`**
![updateCompte](screenshots/13-graphiql-updateCompte.png)

**Mutation `deleteCompte`**
![deleteCompte](screenshots/14-graphiql-deleteCompte.png)

## Auteur

Meryem KALADA