# Products API

My coursework for the Object Oriented Programming module (5COSC019W), built with Java and Spring Boot.

## Running it

You need JDK 25.

    ./mvnw spring-boot:run

The API runs at http://localhost:8080 and Swagger UI is at http://localhost:8080/swagger-ui/index.html.

## Endpoints

| Method | Path | What it does |
|---|---|---|
| GET | `/hello`, `/status`, `/goodbye`, `/info` | Simple text responses |
| GET | `/customers/{id}` | A sample customer with an address |
| GET | `/products` | All products |
| GET | `/products/{id}` | One product, or 404 |
| POST | `/products` | Add a digital product |
| DELETE | `/products/{id}` | Delete a product, or 404 |
| GET | `/products/search?name=` | Search by name, ignoring case |
| GET | `/products/summaries` | One summary line per product |
| GET, POST | `/api/products` | Inheritance exercise |
| POST | `/api/products/digital` | Inheritance exercise, digital product |

## Other work

- Tutorial 0 exercises: `src/main/java/uk/ac/westminster/products_api/tutorial0/`
- UML diagrams: `docs/uml/`
- Design notes: [DESIGN-NOTES.md](DESIGN-NOTES.md)
