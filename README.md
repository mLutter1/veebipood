# Veebipood: Full-Stack Web Shop

An online shop with a **Spring Boot REST API** back end and a **React + TypeScript** front end. It has a product catalogue with categories, a shopping cart, orders, Omniva parcel machine selection, card payments through the **EveryPay** test environment, and an admin area for managing products and categories.

I'm building it on the **Spring & Hibernate: Java for advanced learners** course (Aurora Development, 2026), as I move from Go and JavaScript to the Java/Spring ecosystem. The project is still in progress and grows as the course goes on.

## Tech stack

**Back end**
- Java 21, Spring Boot 4 (Spring Web MVC, Spring Data JPA / Hibernate)
- PostgreSQL (H2 is also included)
- Lombok, MapStruct (DTO ↔ entity mapping)
- springdoc-openapi (Swagger UI)
- `RestTemplate` integrations with external APIs

**Front end** (`/frontend`)
- React 19, TypeScript, Vite
- React Router

## Features

- **Catalogue**: products with price, image, description, stock and an active/inactive flag, grouped into main categories and sub-categories
- **Cart and orders**: create an order from the cart; the total is calculated on the server
- **Payments**: a one-off payment link from the EveryPay demo gateway
- **Delivery**: lists Omniva parcel machines, filtered by country (from Omniva's public locations API)
- **Suppliers**: fetches products from two external APIs (FakeStore and DummyJSON) and merges them into one format
- **Admin**: add, edit and delete products; change stock; turn products on or off; manage categories
- **Accounts**: sign-up and login endpoints, with profile and "my orders" pages (authentication is still in progress)
- Global exception handling that returns JSON errors, and DTOs kept separate from entities

## API overview

Base URL: `http://localhost:4444`. Full interactive docs are at `/swagger-ui/index.html`.

| Area | Endpoints |
|------|-----------|
| Products | `GET /products`, `GET /products/{id}`, `POST /products`, `PUT /products`, `DELETE /products/{id}`, `PATCH /products/{id}/decrease-stock`, `PATCH /products/{id}/increase-stock`, `PATCH /products/{id}/active/{isActive}` |
| Categories | `GET/POST /main-categories`, `DELETE /main-categories/{id}`, `GET/POST /sub-categories`, `GET /sub-categories-by-main-category`, `DELETE /sub-categories/{id}` |
| Orders | `GET /orders`, `POST /orders`, `GET /parcelmachines` |
| Users | `GET /persons`, `POST /signup`, `POST /login` |
| Suppliers | `GET /supplier1`, `GET /supplier2`, `GET /both-suppliers` |

## Running locally

### Back end
1. Create a PostgreSQL database called `DB` on `localhost:5432`, then set your user and password in `src/main/resources/application.properties`.
2. For payments: copy `src/main/resources/application-secrets.example.properties` to `application-secrets.properties` and add your EveryPay demo credentials. Git ignores that file.
3. Start the back end:
   ```bash
   ./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
   ```

### Front end
```bash
cd frontend
npm install
npm run dev                   # http://localhost:5173
```

## Next steps

- Finish authentication (JWT) and link orders to the logged-in user
- Move the API base URL to front-end config and register `RestTemplate` as a bean
- Add unit and integration tests
