# Book Cart API

Spring Boot REST API for managing a user's book shopping cart.

## Layers

- Controller: receives REST requests.
- Service: handles business logic, including quantity validation.
- Repository: uses Spring Data JPA to interact with the database.
- Entity: maps cart items to the `cart_items` table.
- Global exception handler: uses `@ControllerAdvice` for consistent errors.

## Endpoints

| Method | URL | Description |
| --- | --- | --- |
| POST | `/api/cart` | Add a book to the cart |
| GET | `/api/cart/users/{userId}` | Get cart items for a user using `findByUserId()` |
| PUT | `/api/cart/{cartItemId}` | Update cart item quantity |
| DELETE | `/api/cart/{cartItemId}` | Remove a cart item |

## Example Requests

Add a book:

```http
POST /api/cart
Content-Type: application/json

{
  "userId": 1,
  "bookId": 101,
  "bookTitle": "Clean Code",
  "price": 39.99,
  "quantity": 2
}
```

Update quantity:

```http
PUT /api/cart/1
Content-Type: application/json

{
  "quantity": 3
}
```

Run the project:

```bash
mvn spring-boot:run
```
