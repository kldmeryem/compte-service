# compte-service

**Activité Pratique N°1: Implémentation d'un micro-service**

Micro-service de gestion des comptes bancaires, développé avec Spring Boot.

- **Réalisée par:** KALADA Meryem
**Étudiante en M2 Ingénierie Informatique en Big Data et Cloud Computing**
		- **Encadrée par:** Mohamed YOUSSFI

		---

		## 1. Technologies utilisées

- Java 17
		- Spring Boot 3.5.7
		- Spring Web, Spring Data JPA, Spring Data REST
- Base de données H2 (en mémoire)
- Lombok
- ModelMapper
- springdoc-openapi (Swagger UI) 2.8.13
		- Spring for GraphQL

## 2. Architecture du projet

```
ma.enset.compte_service
├── entities        Compte, TypeCompte
├── repositories    CompteRepository (Spring Data)
├── projections     CompteProjection1, CompteProjection2
├── dtos            CompteRequestDTO, CompteResponseDTO
├── mappers         CompteMapper (ModelMapper)
├── service         CompteService, CompteServiceImpl
└── web             CompteRestController, CompteGraphQLController
```

		## 3. Lancer le projet

```bash
git clone https://github.com/kldmeryem/compte-service.git
cd compte-service
		./mvnw spring-boot:run
```

L'application démarre sur le port **8082**.

		## 4. Endpoints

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

		## 5. Étapes réalisées

1. Création du projet Spring Boot (Web, Spring Data JPA, H2, Lombok)
2. Entité JPA `Compte`
		3. Interface `CompteRepository` basée sur Spring Data
4. Test de la couche DAO
5. Web service RESTful
6. Test avec Postman
7. Documentation Swagger
8. API RESTful avec Spring Data REST et projections
9. DTOs et Mappers
10. Couche Service (métier)
11. Web service GraphQL

## 6. Captures d'écran

		### Test de la couche DAO
![DAO](screenshots/01-dao-console.png)

		### Tests Postman
![Postman GET](screenshots/02-postman-get.png)
		![Postman POST](screenshots/03-postman-post.png)

		### Swagger UI
![Swagger](screenshots/04-swagger.png)

		### Spring Data REST et projections
![Spring Data REST](screenshots/05-spring-data-rest.png)

		### GraphQL (GraphiQL)
![GraphQL](screenshots/06-graphiql-allComptes.png)