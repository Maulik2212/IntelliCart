# IntelliCart – Intelligent E-Commerce Platform

**Student:** Maulik Gadwal  
**Registration Number:** RK4P24FSA06  
**Course:** CSF401 – Exploring Java MVC Frameworks  
**Academic Task:** 3 · **Assigned Project:** 6

IntelliCart is a Spring Boot REST application with a lightweight storefront. It models customers, carts, cart items, products, categories, orders and order items. It includes relationship-based reporting endpoints and a starting point for intelligent product discovery.

## Requirements
- Java 17+
- IntelliJ IDEA
- Maven (or use IntelliJ's Maven wrapper/import)
- MySQL 8+ for production profile (optional for initial run; dev uses H2)

## Open and run in IntelliJ IDEA
1. Extract `IntelliCart.zip`.
2. IntelliJ IDEA → **File → Open** → select the extracted `IntelliCart` folder (the folder containing `pom.xml`).
3. Choose **Open as Project** and allow Maven to import dependencies.
4. Set Project SDK to Java 17 or newer.
5. Run `IntelliCartApplication.java`. The default `dev` profile uses an in-memory H2 database.
6. Open `http://localhost:8080` for the storefront.

## Database profiles
- Default `dev`: H2 in-memory database; console at `http://localhost:8080/h2-console`. JDBC URL: `jdbc:h2:mem:intellicartdb`, user `sa`, blank password.
- `prod`: MySQL. Create database `intellicart`, then edit credentials in `application-prod.yml`. Run with VM option `-Dspring.profiles.active=prod` or environment variable `SPRING_PROFILES_ACTIVE=prod`.

## REST API
All entities support CRUD (`GET`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`):
- `/api/customers`
- `/api/carts`
- `/api/cart-items`
- `/api/categories`
- `/api/products`
- `/api/orders`
- `/api/order-items`

### Relationship/query endpoints
- `GET /api/insights/products/category/{name}` – products by category
- `GET /api/insights/orders/customer/{id}` – orders by customer
- `GET /api/insights/cart-items/customer/{id}` – cart items for a customer
- `GET /api/insights/products/top-selling` – top-selling products
- `GET /api/insights/products/low-stock?threshold=5` – low stock
- `GET /api/insights/orders/pending` – pending orders
- `GET /api/insights/revenue/category` – revenue grouped by category
- `GET /api/insights/customers/most-orders` – customers with most orders
- `GET /api/insights/products/never-ordered` – products never ordered
- `GET /api/insights/orders/monthly-count` – monthly order counts
- `GET /api/insights/orders/date-range?start=2026-01-01&end=2026-12-31` – orders in date range

## Actuator
- `/actuator/health`
- `/actuator/info`
- `/actuator/metrics`
- `/actuator/env`

## Sample product JSON
```json
{
  "name": "Wireless Headphones",
  "description": "Bluetooth over-ear headphones",
  "price": 2499.00,
  "stock": 25,
  "imageUrl": "https://example.com/headphones.jpg",
  "categories": []
}
```
Create categories first, then include their IDs in the product `categories` array.

## Notes
- This is an academic starter project, not a production payment/shipping system.
- Product recommendations are represented by the intelligent discovery storefront section and product analytics foundation; a trained ML model or external AI API is not included.
- For real deployments, replace `ddl-auto: update`, configure secrets securely, add authentication/authorization, DTOs, global exception handling and payment-provider integration.
