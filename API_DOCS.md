# REST API Documentation

Base URL:

```text
http://localhost:8080/ECommerceShoppingPlatform/api
```

## 1. GET /products

List products with optional filtering, sorting, and pagination.

Query params:

- `q` (string) keyword search on product name
- `categoryId` (long)
- `minPrice` (double)
- `maxPrice` (double)
- `minRating` (double)
- `sort` (`priceAsc`, `priceDesc`, `ratingDesc`, `nameAsc`)
- `page` (int, default 1)
- `size` (int, default 10)

Example:

```bash
curl "http://localhost:8080/ECommerceShoppingPlatform/api/products?q=phone&minRating=4&sort=priceAsc&page=1&size=5"
```

## 2. GET /products/{id}

Get product details + reviews.

Example:

```bash
curl "http://localhost:8080/ECommerceShoppingPlatform/api/products/1"
```

## 3. GET /categories

List all categories.

```bash
curl "http://localhost:8080/ECommerceShoppingPlatform/api/categories"
```

## 4. GET /cart

Get current session cart.

```bash
curl "http://localhost:8080/ECommerceShoppingPlatform/api/cart"
```

## 5. POST /cart

Add item to session cart.

Request body:

```json
{
  "productId": 1,
  "quantity": 2
}
```

```bash
curl -X POST "http://localhost:8080/ECommerceShoppingPlatform/api/cart" \
  -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":2}'
```

## 6. DELETE /cart/{itemId}

Remove cart item (uses `itemId` as product id in this implementation).

```bash
curl -X DELETE "http://localhost:8080/ECommerceShoppingPlatform/api/cart/1"
```

## 7. POST /orders

Create an order from the session cart.

Request body:

```json
{
  "userId": "guest-user",
  "shippingAddress": "123 Main Street, City"
}
```

```bash
curl -X POST "http://localhost:8080/ECommerceShoppingPlatform/api/orders" \
  -H "Content-Type: application/json" \
  -d '{"userId":"guest-user","shippingAddress":"123 Main Street, City"}'
```

## 8. GET /orders/{id}

Get order details by id.

```bash
curl "http://localhost:8080/ECommerceShoppingPlatform/api/orders/1"
```

## 9. GET /reviews

List reviews.

Optional query param:

- `productId` to get reviews for one product

Examples:

```bash
curl "http://localhost:8080/ECommerceShoppingPlatform/api/reviews"
curl "http://localhost:8080/ECommerceShoppingPlatform/api/reviews?productId=1"
```

## Error Format

Validation and not-found errors return JSON:

```json
{
  "status": 400,
  "message": "Validation message",
  "timestamp": "2026-02-13T09:00:00"
}
```
